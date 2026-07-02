package com.example.backend.entity;


import lombok.Data;

import java.time.LocalDateTime;


@Data
public class UserSearch {

    private Long id;
    
    private Double budget;
    private String fuel; // PETROL, DIESEL, EV, ANY
    private String priority; // MILEAGE, SAFETY, PERFORMANCE, COMFORT, MAINTENANCE
    private String usageType; // CITY, HIGHWAY, FAMILY, OFFICE
    private Integer members;
    
    private LocalDateTime createdAt = LocalDateTime.now();
}
