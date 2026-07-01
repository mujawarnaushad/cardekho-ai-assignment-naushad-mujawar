package com.example.backend.dto;

import com.example.backend.entity.Car;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RecommendationResponse {
    private Car car;
    private Integer score;
    private String reason;
}
