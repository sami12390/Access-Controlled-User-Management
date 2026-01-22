package com.example.registration.repository;

import com.example.registration.model.Pincode;
import org.springframework.data.jpa.repository.JpaRepository;

// import java.util.Optional;

public interface PincodeRepository extends JpaRepository<Pincode, Long> {
    Pincode findByPincode(String pincode);
}
