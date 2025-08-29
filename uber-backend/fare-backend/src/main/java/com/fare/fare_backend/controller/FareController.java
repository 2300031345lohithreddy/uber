package com.fare.fare_backend.controller;

import com.fare.fare_backend.model.Fare;
import com.fare.fare_backend.service.UberFareService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/fares") // ✅ plural 'fares'
@CrossOrigin(origins = "http://localhost:5173") // allow frontend
public class FareController {

    @Autowired
    private UberFareService uberFareService;

    // Temporary storage for fares
    private List<Fare> fareList = new ArrayList<>();

    // ✅ Estimate fare
    @PostMapping("/estimate")
    public Fare estimateFare(@RequestBody Fare fareRequest) {
        String pickup = fareRequest.getPickupLocation();
        String drop = fareRequest.getDropLocation();

        // Call service with strings (NOT doubles)
        String estimatedFare = uberFareService.getFareEstimate(pickup, drop);

        Fare response = new Fare();
        response.setProvider("Uber");
        response.setPickupLocation(pickup);
        response.setDropLocation(drop);
        response.setDistance(10.0); // mock value
        response.setFare(Double.parseDouble(estimatedFare.replaceAll("[^0-9]", "")));

        return response;
    }

    // ✅ Compare fare (just reuse estimate for now)
    @PostMapping("/compare")
    public Fare compareFare(@RequestBody Fare fareRequest) {
        return estimateFare(fareRequest);
    }

    // ✅ Save fare to in-memory list
    @PostMapping("/save")
    public Fare saveFare(@RequestBody Fare fare) {
        fareList.add(fare);
        return fare;
    }

    // ✅ Get all saved fares
    @GetMapping("/all")
    public List<Fare> getAllFares() {
        return fareList;
    }
}
