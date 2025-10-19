package com.example.Vehicle_Service.model;

import jakarta.persistence.*;

@Entity
@Table(name = "vehicles")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long serviceId;

    @Column(name = "vehicle_type", nullable = false)
    private String vehicleType;

    @Column(name = "service_year", nullable = false)
    private Integer serviceYear;

    @Column(name = "model", nullable = false)
    private String model;

    @Column(name = "owner_name", nullable = false)
    private String ownerName;

    @Column(name = "service_details")
    private String serviceDetails;

    // Constructors
    public Vehicle() {}

    public Vehicle(String vehicleType, Integer serviceYear, String model, String ownerName, String serviceDetails) {
        this.vehicleType = vehicleType;
        this.serviceYear = serviceYear;
        this.model = model;
        this.ownerName = ownerName;
        this.serviceDetails = serviceDetails;
    }

    // Getters and Setters
    public Long getServiceId() { return serviceId; }
    public void setServiceId(Long serviceId) { this.serviceId = serviceId; }

    public String getVehicleType() { return vehicleType; }
    public void setVehicleType(String vehicleType) { this.vehicleType = vehicleType; }

    public Integer getServiceYear() { return serviceYear; }
    public void setServiceYear(Integer serviceYear) { this.serviceYear = serviceYear; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }

    public String getServiceDetails() { return serviceDetails; }  // This is the missing method!
    public void setServiceDetails(String serviceDetails) { this.serviceDetails = serviceDetails; }
}
