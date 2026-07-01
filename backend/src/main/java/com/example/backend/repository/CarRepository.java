package com.example.backend.repository;

import com.example.backend.entity.Car;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CarRepository extends JpaRepository<Car, Long> {
    List<Car> findByYearBetween(Integer startYear, Integer endYear);
}
