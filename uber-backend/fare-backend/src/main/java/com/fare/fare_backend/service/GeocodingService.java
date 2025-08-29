package com.fare.fare_backend.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class GeocodingService {

    @Value("${google.maps.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate;

    public GeocodingService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public Map<String, Double> getCoordinates(String address) {
        Map<String, Double> coords = new HashMap<>();
        try {
            // Simplified mock response
            coords.put("lat", 17.385044); // Replace with real API call
            coords.put("lng", 78.486671);
        } catch (Exception e) {
            coords.put("lat", 0.0);
            coords.put("lng", 0.0);
        }
        return coords;
    }
}
