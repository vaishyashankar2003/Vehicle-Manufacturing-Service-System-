package com.example.vehicle;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ServiceCenter {
    private Vehicle vehicle;
    private String serviceType;

    @Autowired
    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public void performService() {
        vehicle.displayVehicleInfo();
        System.out.println("Service Type: " + serviceType);
    }
}
