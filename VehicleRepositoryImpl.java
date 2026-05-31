package com.name.vehicleregistration.repository.impl;

import com.name.vehicleregistration.model.Vehicle;
import com.name.vehicleregistration.repository.VehicleRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

@Repository
public class VehicleRepositoryImpl implements VehicleRepository {
    private final List<Vehicle> vehicleList = new ArrayList<>();
    private final AtomicInteger idCounter = new AtomicInteger(1);

    @Override
    public List<Vehicle> findAll() {
        return vehicleList;
    }

    @Override
    public Optional<Vehicle> findById(Integer id) {
        return vehicleList.stream()
                .filter(v -> v.getId().equals(id))
                .findFirst();
    }

    @Override
    public Vehicle save(Vehicle vehicle) {
        // Si no tiene ID, es nuevo → asignamos uno
        if (vehicle.getId() == null) {
            vehicle.setId(idCounter.getAndIncrement());
            vehicleList.add(vehicle);
        } else {
            // Si ya tiene ID, actualizamos
            deleteById(vehicle.getId());
            vehicleList.add(vehicle);
        }
        return vehicle;
    }

    @Override
    public void deleteById(Integer id) {
        vehicleList.removeIf(v -> v.getId().equals(id));
    }

}
