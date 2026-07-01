package com.example.backend.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_search")
@Data
public class UserSearch {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private Double budget;
    private String fuel; // PETROL, DIESEL, EV, ANY
    private String priority; // MILEAGE, SAFETY, PERFORMANCE, COMFORT, MAINTENANCE
    private String usageType; // CITY, HIGHWAY, FAMILY, OFFICE
    private Integer members;
    
    private LocalDateTime createdAt = LocalDateTime.now();
}
