package com.example.registration.controller;

import com.example.registration.model.Location;
import com.example.registration.model.Pincode;
import com.example.registration.repository.PincodeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/zipcode")
@CrossOrigin(origins = "*") // Optional: for React frontend
public class ZipCodeController {

    @Autowired
    private PincodeRepository pincodeRepository;

    // When user enters ZIP code on registration page
    @GetMapping("/{pin}")
    public Location getLocationByPin(@PathVariable String pin) {
        Pincode pincode = pincodeRepository.findByPincode(pin);
        if (pincode == null) {
            return null; // No data found for given PIN
        }

        // Prepare response for frontend
        return new Location(
                pincode.getCountry().getName(),
                pincode.getState().getStateName(),
                pincode.getCity().getCityName()
        );
    }
}
