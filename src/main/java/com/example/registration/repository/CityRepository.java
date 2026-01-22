package com.example.registration.repository;

import com.example.registration.model.City;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CityRepository extends JpaRepository<City, Long> {
    List<City> findByStateId(Long stateId);
    Optional<City> findByCityName(String cityName);
}
