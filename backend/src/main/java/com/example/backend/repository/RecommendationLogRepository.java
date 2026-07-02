package com.example.backend.repository;

import com.example.backend.entity.RecommendationLog;
import org.springframework.stereotype.Repository;
import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class RecommendationLogRepository {

    private final DataStore dataStore;

    public RecommendationLog save(RecommendationLog log) {
        if (log.getId() == null) {
            log.setId(dataStore.generateRecommendationLogId());
            dataStore.getRecommendationLogs().add(log);
        }
        dataStore.saveData();
        return log;
    }
}
