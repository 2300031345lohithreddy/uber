package com.fare.fare_backend.service;

import org.springframework.stereotype.Service;

@Service
public class UberFareService {

    public String getFareEstimate(String pickup, String drop) {
        // Mock fare calculation (later you can connect Uber API)
        double baseFare = 50;   // base fare
        double perKm = 12;      // per km rate
        double distance = 10.0; // mock distance for now

        double fare = baseFare + (distance * perKm);

        return String.valueOf(fare);
    }
}
