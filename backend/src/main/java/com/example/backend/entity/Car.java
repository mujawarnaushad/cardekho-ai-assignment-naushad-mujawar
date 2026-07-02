package com.example.backend.entity;


import lombok.Data;

import java.time.LocalDateTime;


@Data
public class Car {

    private Long id;
    
    private String make;
    private String model;
    private String variantName;
    private Double price;
    private String fuelType; // PETROL, DIESEL, EV
    private Double mileage;
    private Integer safetyRating; // 1-5
    private String bodyType; // SUV, HATCHBACK, SEDAN, etc.
    private Integer seatCount;
    private String imageUrl;
    

    private Integer year;
    
    private String primaryUsageFit;
    private String topPriorityFit;
    
    private String priceDisplay;
    private String priceSegment;
    
    private LocalDateTime createdAt = LocalDateTime.now();
}
