package com.example.registration.repository;

import com.example.registration.model.State;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StateRepository extends JpaRepository<State, Long> {
    List<State> findByCountryId(Long countryId);
    Optional<State> findByStateName(String stateName);
}
