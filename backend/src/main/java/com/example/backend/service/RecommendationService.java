package com.example.backend.service;

import com.example.backend.dto.RecommendationRequest;
import com.example.backend.dto.RecommendationResponse;
import com.example.backend.entity.Car;
import com.example.backend.entity.RecommendationLog;
import com.example.backend.entity.UserSearch;
import com.example.backend.repository.CarRepository;
import com.example.backend.repository.RecommendationLogRepository;
import com.example.backend.repository.UserSearchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RecommendationService {

    private final CarRepository carRepository;
    private final UserSearchRepository userSearchRepository;
    private final RecommendationLogRepository recommendationLogRepository;

    public List<RecommendationResponse> getRecommendations(RecommendationRequest request) {
        List<Car> allCars;
        if (request.getMinYear() != null && request.getMaxYear() != null) {
            allCars = carRepository.findByYearBetween(request.getMinYear(), request.getMaxYear());
        } else {
            allCars = carRepository.findAll();
        }

        // Save Search
        UserSearch search = new UserSearch();
        search.setBudget(request.getBudget());
        search.setFuel(request.getFuel());
        search.setPriority(request.getPriority());
        search.setUsageType(request.getUsage());
        search.setMembers(request.getMembers());
        search = userSearchRepository.save(search);
        
        List<RecommendationResponse> scoredCars = new ArrayList<>();
        
        for (Car car : allCars) {
            // Strict Budget Filter
            boolean budgetMatch = false;
            if (request.getBudget() != null) {
                if (request.getBudget() == 1000000 && car.getPrice() <= 1000000) {
                    budgetMatch = true;
                } else if (request.getBudget() == 1500000 && car.getPrice() > 1000000 && car.getPrice() <= 1500000) {
                    budgetMatch = true;
                } else if (request.getBudget() == 2500000 && car.getPrice() > 1500000 && car.getPrice() <= 2500000) {
                    budgetMatch = true;
                } else if (request.getBudget() == 5000000 && car.getPrice() > 2500000) {
                    budgetMatch = true;
                }
                if (!budgetMatch) continue; // skip car if it doesn't match budget range
            }

            // Strict Fuel Filter
            if (request.getFuel() != null && !request.getFuel().equalsIgnoreCase("ANY")) {
                if (!request.getFuel().equalsIgnoreCase(car.getFuelType())) {
                    continue; // skip car if fuel type doesn't match strictly
                }
            }

            int score = 0;
            StringBuilder reason = new StringBuilder();
            
            // 1. Budget Match (already filtered, just add score/reason)
            score += 40;
            reason.append("Fits your budget perfectly. ");

            // 2. Fuel Match (already filtered, just add score/reason)
            score += 20;
            reason.append("Matches your preferred fuel type. ");

            // 3. Usage Match (20 pts)
            if (request.getUsage() != null && request.getUsage().equalsIgnoreCase(car.getPrimaryUsageFit())) {
                score += 20;
                reason.append("Perfectly matches your primary usage. ");
            }

            // 4. Priority Match (20 pts)
            if (request.getPriority() != null && request.getPriority().equalsIgnoreCase(car.getTopPriorityFit())) {
                score += 20;
                reason.append("Aligns with your top priority. ");
            }
            
            // 5. Members Match
            if (request.getMembers() != null) {
                if (request.getMembers() == 2 && car.getSeatCount() <= 2) {
                    score += 10;
                    reason.append("Ideal for 1-2 members. ");
                } else if (request.getMembers() == 5 && car.getSeatCount() >= 4 && car.getSeatCount() <= 5) {
                    score += 10;
                    reason.append("Great for a small family. ");
                } else if (request.getMembers() == 7 && car.getSeatCount() >= 6) {
                    score += 10;
                    reason.append("Spacious enough for a large family. ");
                }
            }

            scoredCars.add(new RecommendationResponse(car, score, reason.toString().trim()));
        }

        // Sort by score descending
        scoredCars.sort(Comparator.comparingInt(RecommendationResponse::getScore).reversed());
        
        // Take top 3
        List<RecommendationResponse> top3 = scoredCars.stream().limit(3).collect(Collectors.toList());
        
        // Save Recommendation Log
        for (RecommendationResponse resp : top3) {
            RecommendationLog log = new RecommendationLog();
            log.setSearchId(search.getId());
            log.setCarId(resp.getCar().getId());
            log.setScore(resp.getScore());
            log.setReason(resp.getReason());
            recommendationLogRepository.save(log);
        }

        return top3;
    }
}
