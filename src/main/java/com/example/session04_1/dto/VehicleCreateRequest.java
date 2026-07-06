package com.example.session04_1.dto;

import com.example.session04_1.entity.VehicleType;

public class VehicleCreateRequest {

    private String licensePlate;
    private String color;
    private VehicleType vehicleType;

    public VehicleCreateRequest() {
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public String getColor() {
        return color;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }
}