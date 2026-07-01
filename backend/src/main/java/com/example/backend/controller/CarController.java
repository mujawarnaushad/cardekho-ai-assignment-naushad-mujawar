package com.example.backend.controller;

import com.example.backend.dto.RecommendationRequest;
import com.example.backend.dto.RecommendationResponse;
import com.example.backend.entity.Car;
import com.example.backend.entity.UserSearch;
import com.example.backend.repository.CarRepository;
import com.example.backend.repository.UserSearchRepository;
import com.example.backend.service.RecommendationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class CarController {

    private final CarRepository carRepository;
    private final RecommendationService recommendationService;
    private final UserSearchRepository userSearchRepository;

    public CarController(CarRepository carRepository, RecommendationService recommendationService, UserSearchRepository userSearchRepository) {
        this.carRepository = carRepository;
        this.recommendationService = recommendationService;
        this.userSearchRepository = userSearchRepository;
    }

    @GetMapping("/cars")
    public List<Car> getCars() {
        return carRepository.findAll();
    }

    @GetMapping("/cars/filter")
    public List<Car> filterCars(@RequestParam(required = false) Integer minYear,
                                @RequestParam(required = false) Integer maxYear) {
        if (minYear != null && maxYear != null) {
            return carRepository.findByYearBetween(minYear, maxYear);
        }
        return carRepository.findAll();
    }

    @PostMapping("/recommend")
    public List<RecommendationResponse> recommend(@RequestBody RecommendationRequest request) {
        return recommendationService.getRecommendations(request);
    }

    @GetMapping("/compare")
    public List<Car> compare(@RequestParam List<Long> ids) {
        return carRepository.findAllById(ids);
    }

    @PostMapping("/search")
    public UserSearch saveSearch(@RequestBody UserSearch search) {
        return userSearchRepository.save(search);
    }
}
