package com.name.vehicleregistration.service.impl;

import com.name.vehicleregistration.controller.dtos.VehicleRequest;
import com.name.vehicleregistration.controller.dtos.VehicleResponse;
import com.name.vehicleregistration.model.Vehicle;
import com.name.vehicleregistration.repository.VehicleRepository;
import com.name.vehicleregistration.service.VehicleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class VehicleServiceImpl implements VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    List <VehicleResponse> vehicleResponseList = new ArrayList<>();



    @Override
    public List<VehicleResponse> getAllVehicles() {
        log.info("Obteniendo lista de vehículos");
        return vehicleRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }


public VehicleResponse getVehicleById(Integer id) throws Exception {
    log.info("Obteniendo vehículo por ID: {}", id);
    Vehicle vehicle = vehicleRepository.findById(id)
            .orElseThrow(() -> new Exception("Vehículo no encontrado con ID: " + id));
    return toResponse(vehicle);
    }

    @Override
    public VehicleResponse saveVehicle(VehicleRequest request) {
        log.info("Guardando nuevo vehículo");
        Vehicle vehicle = toModel(request);
        vehicle.setId(null); // forzamos autogeneración de ID
        return toResponse(vehicleRepository.save(vehicle));
    }

    @Override
    public VehicleResponse updateById(Integer id, VehicleRequest request) throws Exception {
        log.info("Actualizando vehículo con ID: {}", id);
        vehicleRepository.findById(id)
                .orElseThrow(() -> new Exception("Vehículo no encontrado con ID: " + id));
        Vehicle vehicle = toModel(request);
        vehicle.setId(id);
        return toResponse(vehicleRepository.save(vehicle));
    }
    @Override
    public void deleteVehicle(Integer id) throws Exception {
        log.info("Eliminando vehículo con ID: {}", id);
        vehicleRepository.findById(id)
                .orElseThrow(() -> new Exception("Vehículo no encontrado con ID: " + id));
        vehicleRepository.deleteById(id);
    }

    private VehicleResponse toResponse(Vehicle v) {
        VehicleResponse r = new VehicleResponse();
        r.setId(v.getId());
        r.setBrand(v.getBrand());
        r.setModel(v.getModel());
        r.setMilleage(v.getMilleage());
        r.setPrice(v.getPrice());
        r.setYear(v.getYear());
        r.setDescription(v.getDescription());
        r.setColour(v.getColour());
        r.setFuelType(v.getFuelType());
        r.setNumDoors(v.getNumDoors());
        return r;
    }

    private Vehicle toModel(VehicleRequest r) {
        Vehicle v = new Vehicle();
        v.setBrand(r.getBrand());
        v.setModel(r.getModel());
        v.setMilleage(r.getMilleage());
        v.setPrice(r.getPrice());
        v.setYear(r.getYear());
        v.setDescription(r.getDescription());
        v.setColour(r.getColour());
        v.setFuelType(r.getFuelType());
        v.setNumDoors(r.getNumDoors());
        return v;
    }


}
