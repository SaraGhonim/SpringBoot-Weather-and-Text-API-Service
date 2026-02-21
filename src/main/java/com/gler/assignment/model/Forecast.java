package com.gler.assignment.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.time.LocalDate;

@Entity
public class Forecast {
    @Id
    private LocalDate date; // We use the date as the unique ID
    private Double maxTemperature;
    private Double maxHumidity;
    private Double maxWindSpeed;

    // Standard Getters and Setters
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public Double getMaxTemperature() { return maxTemperature; }
    public void setMaxTemperature(Double maxTemperature) { this.maxTemperature = maxTemperature; }
    public Double getMaxHumidity() { return maxHumidity; }
    public void setMaxHumidity(Double maxHumidity) { this.maxHumidity = maxHumidity; }
    public Double getMaxWindSpeed() { return maxWindSpeed; }
    public void setMaxWindSpeed(Double maxWindSpeed) { this.maxWindSpeed = maxWindSpeed; }
}