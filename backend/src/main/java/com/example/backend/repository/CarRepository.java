package com.example.backend.repository;

import com.example.backend.entity.Car;
import org.springframework.stereotype.Repository;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;
import java.util.ArrayList;

@Repository
@RequiredArgsConstructor
public class CarRepository {

    private final DataStore dataStore;

    public long count() {
        return dataStore.getCars().size();
    }

    public List<Car> findAll() {
        return dataStore.getCars();
    }

    public List<Car> findByYearBetween(Integer startYear, Integer endYear) {
        return dataStore.getCars().stream()
                .filter(car -> car.getYear() != null && car.getYear() >= startYear && car.getYear() <= endYear)
                .collect(Collectors.toList());
    }

    public List<Car> saveAll(Iterable<Car> cars) {
        List<Car> savedCars = new ArrayList<>();
        for (Car car : cars) {
            if (car.getId() == null) {
                car.setId(dataStore.generateCarId());
                dataStore.getCars().add(car);
            }
            savedCars.add(car);
        }
        dataStore.saveData();
        return savedCars;
    }

    public List<Car> findAllById(Iterable<Long> ids) {
        List<Long> idList = new ArrayList<>();
        ids.forEach(idList::add);
        return dataStore.getCars().stream()
                .filter(car -> idList.contains(car.getId()))
                .collect(Collectors.toList());
    }
}
