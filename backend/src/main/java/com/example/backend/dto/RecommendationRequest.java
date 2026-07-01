package com.example.backend.dto;

import lombok.Data;

@Data
public class RecommendationRequest {
    private Double budget;
    private String fuel;
    private String priority;
    private String usage;
    private Integer members;
    private Integer minYear;
    private Integer maxYear;
}
