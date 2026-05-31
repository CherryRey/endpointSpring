package com.name.vehicleregistration.service;

import com.name.vehicleregistration.controller.dtos.VehicleRequest;
import com.name.vehicleregistration.controller.dtos.VehicleResponse;

import java.util.List;

public interface VehicleService {
    List<VehicleResponse> getAllVehicles();

    VehicleResponse getVehicleById(Integer id) throws Exception;
    VehicleResponse updateById(Integer id, VehicleRequest vehicleRequest) throws Exception;
    VehicleResponse saveVehicle(VehicleRequest vehicleRequest);
    void deleteVehicle(Integer id) throws Exception;




}
