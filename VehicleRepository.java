package com.name.vehicleregistration.repository;

import com.name.vehicleregistration.model.Vehicle;

import java.util.List;
import java.util.Optional;

public interface VehicleRepository {
    public List<Vehicle> findAll();
    Optional<Vehicle> findById(Integer id);
    Vehicle save(Vehicle vehicle);
    void deleteById(Integer id);

}
