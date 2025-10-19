package com.example.Vehicle_Service.service;


import com.example.Vehicle_Service.model.Vehicle;
import java.util.List;

public interface VehicleService {

    // Basic CRUD operations
    Vehicle saveVehicle(Vehicle vehicle);
    List<Vehicle> getAllVehicles();
    Vehicle getVehicleById(Long serviceId);
    Vehicle updateVehicle(Vehicle vehicle, Long serviceId);
    void deleteVehicle(Long serviceId);

    // Lab Sheet specific operations
    List<Vehicle> getVehiclesByServiceYear(Integer serviceYear);
    String getVehicleTypeByServiceId(Long serviceId);
    void deleteVehiclesByServiceYear(Integer serviceYear);
}
