package com.example.backend.repository;

import com.example.backend.entity.Car;
import com.example.backend.entity.RecommendationLog;
import com.example.backend.entity.UserSearch;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import jakarta.annotation.PostConstruct;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class DataStore {

    @Value("${app.data.file.path:data.json}")
    private String dataFilePath;

    private final ObjectMapper objectMapper;

    private AppData appData = new AppData();
    private final AtomicLong carIdCounter = new AtomicLong(0);
    private final AtomicLong userSearchIdCounter = new AtomicLong(0);
    private final AtomicLong recommendationLogIdCounter = new AtomicLong(0);

    public DataStore() {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
    }

    @PostConstruct
    public void loadData() {
        File file = new File(dataFilePath);
        if (file.exists()) {
            try {
                this.appData = objectMapper.readValue(file, AppData.class);
                // Initialize counters based on max ID
                appData.getCars().forEach(c -> updateCounter(carIdCounter, c.getId()));
                appData.getUserSearches().forEach(u -> updateCounter(userSearchIdCounter, u.getId()));
                appData.getRecommendationLogs().forEach(r -> updateCounter(recommendationLogIdCounter, r.getId()));
                System.out.println("Loaded data from " + dataFilePath);
            } catch (IOException e) {
                System.err.println("Error reading data file: " + e.getMessage());
                this.appData = new AppData();
            }
        } else {
            System.out.println("No data file found, initializing empty DataStore.");
            this.appData = new AppData();
        }
    }

    private void updateCounter(AtomicLong counter, Long id) {
        if (id != null) {
            long currentMax = counter.get();
            while (id > currentMax) {
                if (counter.compareAndSet(currentMax, id)) {
                    break;
                }
                currentMax = counter.get();
            }
        }
    }

    public synchronized void saveData() {
        try {
            File file = new File(dataFilePath);
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(file, appData);
        } catch (IOException e) {
            System.err.println("Error saving data file: " + e.getMessage());
        }
    }

    public List<Car> getCars() {
        return appData.getCars();
    }

    public List<UserSearch> getUserSearches() {
        return appData.getUserSearches();
    }

    public List<RecommendationLog> getRecommendationLogs() {
        return appData.getRecommendationLogs();
    }

    public Long generateCarId() {
        return carIdCounter.incrementAndGet();
    }

    public Long generateUserSearchId() {
        return userSearchIdCounter.incrementAndGet();
    }

    public Long generateRecommendationLogId() {
        return recommendationLogIdCounter.incrementAndGet();
    }

    @Data
    public static class AppData {
        private List<Car> cars = new ArrayList<>();
        private List<UserSearch> userSearches = new ArrayList<>();
        private List<RecommendationLog> recommendationLogs = new ArrayList<>();
    }
}
