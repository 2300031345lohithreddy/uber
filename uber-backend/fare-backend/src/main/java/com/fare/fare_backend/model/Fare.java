package com.fare.fare_backend.model;

public class Fare {
    private String provider;
    private String pickupLocation;
    private String dropLocation;
    private Double distance;
    private Double fare;

    // getters & setters
    public String getProvider() { return provider; }
    public void setProvider(String provider) { this.provider = provider; }

    public String getPickupLocation() { return pickupLocation; }
    public void setPickupLocation(String pickupLocation) { this.pickupLocation = pickupLocation; }

    public String getDropLocation() { return dropLocation; }
    public void setDropLocation(String dropLocation) { this.dropLocation = dropLocation; }

    public Double getDistance() { return distance; }
    public void setDistance(Double distance) { this.distance = distance; }

    public Double getFare() { return fare; }
    public void setFare(Double fare) { this.fare = fare; }
}
