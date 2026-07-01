package com.example.backend.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "cars")
@Data
public class Car {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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
    
    @jakarta.persistence.Column(name = "\"year\"")
    private Integer year;
    
    private String primaryUsageFit;
    private String topPriorityFit;
    
    private String priceDisplay;
    private String priceSegment;
    
    private LocalDateTime createdAt = LocalDateTime.now();
}
