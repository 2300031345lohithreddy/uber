package com.fare.fare_backend.model;

public class FareResponse {
    private String provider;
    private double estimatedFare;
    private String type;
    private String time;

    public FareResponse(String provider, double estimatedFare, String type, String time) {
        this.provider = provider;
        this.estimatedFare = estimatedFare;
        this.type = type;
        this.time = time;
    }

    public String getProvider() { return provider; }
    public double getEstimatedFare() { return estimatedFare; }
    public String getType() { return type; }
    public String getTime() { return time; }
}
