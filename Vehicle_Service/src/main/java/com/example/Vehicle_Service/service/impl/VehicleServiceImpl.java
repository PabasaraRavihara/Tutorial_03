package com.example.Vehicle_Service.service.impl;


import com.example.Vehicle_Service.model.Vehicle;
import com.example.Vehicle_Service.repository.VehicleRepository;
import com.example.Vehicle_Service.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VehicleServiceImpl implements VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    @Override
    public Vehicle saveVehicle(Vehicle vehicle) {
        return vehicleRepository.save(vehicle);
    }

    @Override
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    @Override
    public Vehicle getVehicleById(Long serviceId) {
        return vehicleRepository.findById(serviceId)
                .orElseThrow(() -> new RuntimeException("Vehicle not found with service ID: " + serviceId));
    }

    @Override
    public Vehicle updateVehicle(Vehicle vehicle, Long serviceId) {
        Vehicle existingVehicle = vehicleRepository.findById(serviceId)
                .orElseThrow(() -> new RuntimeException("Vehicle not found with service ID: " + serviceId));

        existingVehicle.setVehicleType(vehicle.getVehicleType());
        existingVehicle.setServiceYear(vehicle.getServiceYear());
        existingVehicle.setModel(vehicle.getModel());
        existingVehicle.setOwnerName(vehicle.getOwnerName());
        existingVehicle.setServiceDetails(vehicle.getServiceDetails());

        return vehicleRepository.save(existingVehicle);
    }

    @Override
    public void deleteVehicle(Long serviceId) {
        Vehicle existingVehicle = vehicleRepository.findById(serviceId)
                .orElseThrow(() -> new RuntimeException("Vehicle not found with service ID: " + serviceId));
        vehicleRepository.deleteById(serviceId);
    }

    // Question 1 Implementation: Get vehicles by service year
    @Override
    public List<Vehicle> getVehiclesByServiceYear(Integer serviceYear) {
        return vehicleRepository.findByServiceYear(serviceYear);
    }

    // Question 2 Implementation: Get vehicle type by service ID
    @Override
    public String getVehicleTypeByServiceId(Long serviceId) {
        Optional<String> vehicleType = vehicleRepository.findVehicleTypeByServiceId(serviceId);
        return vehicleType.orElseThrow(() -> new RuntimeException("Vehicle not found with service ID: " + serviceId));
    }

    // Question 3 Implementation: Delete vehicles by service year
    @Override
    public void deleteVehiclesByServiceYear(Integer serviceYear) {
        vehicleRepository.deleteByServiceYear(serviceYear);
    }
}