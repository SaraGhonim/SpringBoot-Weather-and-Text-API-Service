package com.gler.assignment.dto;

import jakarta.validation.constraints.NotNull;

public class ForecastRequest {
    @NotNull(message = "addTemprature is mandatory")
    private Boolean addTemprature;

    @NotNull(message = "addHumidity is mandatory")
    private Boolean addHumidity;

    @NotNull(message = "addWindSpeed is mandatory")
    private Boolean addWindSpeed;

    // Getters and Setters
    public Boolean getAddTemprature() { return addTemprature; }
    public void setAddTemprature(Boolean addTemprature) { this.addTemprature = addTemprature; }
    public Boolean getAddHumidity() { return addHumidity; }
    public void setAddHumidity(Boolean addHumidity) { this.addHumidity = addHumidity; }
    public Boolean getAddWindSpeed() { return addWindSpeed; }
    public void setAddWindSpeed(Boolean addWindSpeed) { this.addWindSpeed = addWindSpeed; }
}