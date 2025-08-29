package com.fare.fare_backend.controller;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Map;

@Service
public class GeocodingController {

    public double[] getCoordinates(String address) {
        try {
            String encodedAddress = URLEncoder.encode(address, StandardCharsets.UTF_8);
            String url = UriComponentsBuilder
                    .fromHttpUrl("https://nominatim.openstreetmap.org/search")
                    .queryParam("q", encodedAddress)
                    .queryParam("format", "json")
                    .queryParam("limit", 1)
                    .toUriString();

            RestTemplate restTemplate = new RestTemplate();
            Map[] results = restTemplate.getForObject(url, Map[].class);

            if (results != null && results.length > 0) {
                double lat = Double.parseDouble(results[0].get("lat").toString());
                double lon = Double.parseDouble(results[0].get("lon").toString());
                return new double[]{lat, lon};
            } else {
                throw new RuntimeException("No coordinates found for: " + address);
            }
        } catch (Exception e) {
            throw new RuntimeException("Error fetching coordinates: " + e.getMessage(), e);
        }
    }
}
