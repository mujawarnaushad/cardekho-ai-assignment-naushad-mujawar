package com.example.backend.entity;


import lombok.Data;

import java.time.LocalDateTime;


@Data
public class RecommendationLog {

    private Long id;
    
    private Long searchId;
    private Long carId;
    private Integer score;
    private String reason;
    
    private LocalDateTime createdAt = LocalDateTime.now();
}
