package com.example.Vehicle_Service.controller;


import com.example.Vehicle_Service.model.Vehicle;
import com.example.Vehicle_Service.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/vehicles")
@CrossOrigin(origins = "*")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    // Basic CRUD endpoints
    @PostMapping
    public ResponseEntity<Vehicle> saveVehicle(@RequestBody Vehicle vehicle) {
        return new ResponseEntity<>(vehicleService.saveVehicle(vehicle), HttpStatus.CREATED);
    }

    @GetMapping
    public List<Vehicle> getAllVehicles() {
        return vehicleService.getAllVehicles();
    }

    @GetMapping("/{serviceId}")
    public ResponseEntity<Vehicle> getVehicleById(@PathVariable Long serviceId) {
        return new ResponseEntity<>(vehicleService.getVehicleById(serviceId), HttpStatus.OK);
    }

    @PutMapping("/{serviceId}")
    public ResponseEntity<Vehicle> updateVehicle(@PathVariable Long serviceId, @RequestBody Vehicle vehicle) {
        return new ResponseEntity<>(vehicleService.updateVehicle(vehicle, serviceId), HttpStatus.OK);
    }

    @DeleteMapping("/{serviceId}")
    public ResponseEntity<String> deleteVehicle(@PathVariable Long serviceId) {
        vehicleService.deleteVehicle(serviceId);
        return new ResponseEntity<>("Vehicle deleted successfully.", HttpStatus.OK);
    }

    // Question 1 Endpoint: Get vehicles by service year
    @GetMapping("/by-year/{year}")
    public ResponseEntity<List<Vehicle>> getVehiclesByServiceYear(@PathVariable Integer year) {
        List<Vehicle> vehicles = vehicleService.getVehiclesByServiceYear(year);
        return new ResponseEntity<>(vehicles, HttpStatus.OK);
    }

    // Question 2 Endpoint: Get vehicle type by service ID
    @GetMapping("/{serviceId}/vehicle-type")
    public ResponseEntity<Map<String, String>> getVehicleTypeByServiceId(@PathVariable Long serviceId) {
        String vehicleType = vehicleService.getVehicleTypeByServiceId(serviceId);
        return new ResponseEntity<>(Map.of("vehicleType", vehicleType), HttpStatus.OK);
    }

    // Question 3 Endpoint: Delete vehicles by service year
    @DeleteMapping("/by-year/{year}")
    public ResponseEntity<Map<String, String>> deleteVehiclesByServiceYear(@PathVariable Integer year) {
        vehicleService.deleteVehiclesByServiceYear(year);
        return new ResponseEntity<>(
                Map.of("message", "All vehicle records for year " + year + " deleted successfully."),
                HttpStatus.OK
        );
    }
}