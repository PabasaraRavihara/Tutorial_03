package com.example.Vehicle_Service.repository;


import com.example.Vehicle_Service.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    // Question 1: Retrieve vehicles by service year
    List<Vehicle> findByServiceYear(Integer serviceYear);

    // Question 2: Retrieve only vehicle type by service ID
    @Query("SELECT v.vehicleType FROM Vehicle v WHERE v.serviceId = :serviceId")
    Optional<String> findVehicleTypeByServiceId(@Param("serviceId") Long serviceId);

    // Question 3: Delete vehicles by service year
    @Modifying
    @Transactional
    @Query("DELETE FROM Vehicle v WHERE v.serviceYear = :year")
    void deleteByServiceYear(@Param("year") Integer serviceYear);
}
