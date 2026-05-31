package com.name.vehicleregistration.controller;

import com.name.vehicleregistration.controller.dtos.VehicleRequest;
import com.name.vehicleregistration.controller.dtos.VehicleResponse;
import com.name.vehicleregistration.service.VehicleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/vehicles")
@Tag(name = "Vehicles", description = "API para la gestión de vehículos")
public class VehicleController {

    @Autowired
    private  VehicleService vehicleService;

    @Operation(summary = "Obtener todos los vehículos")
    @ApiResponse(responseCode = "200", description = "Lista de vehículos obtenida correctamente")
    @GetMapping
    public ResponseEntity<List<VehicleResponse>> getVehicles() {
        log.info("GET /vehicles");
        return ResponseEntity.ok(vehicleService.getAllVehicles());
    }

    @Operation(summary = "Obtener un vehículo por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Vehículo encontrado"),
            @ApiResponse(responseCode = "404", description = "Vehículo no encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<?> getVehicleById(
            @Parameter(description = "ID del vehículo") @PathVariable Integer id) {
        log.info("GET /vehicles/{}", id);
        try {
            return ResponseEntity.ok(vehicleService.getVehicleById(id));
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Añadir un nuevo vehículo")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Vehículo creado correctamente"),
            @ApiResponse(responseCode = "400", description = "Error en la petición")
    })
    @PostMapping
    public ResponseEntity<?> addVehicle(@RequestBody VehicleRequest vehicleRequest) {
        log.info("POST /vehicles");
        try {
            return ResponseEntity.ok(vehicleService.saveVehicle(vehicleRequest));
        } catch (Exception e) {
            log.error("Error al guardar: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }

    @Operation(summary = "Actualizar un vehículo por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Vehículo actualizado correctamente"),
            @ApiResponse(responseCode = "404", description = "Vehículo no encontrado")
    })
    @PutMapping("/{id}")
    public ResponseEntity<?> updateVehicle(
            @Parameter(description = "ID del vehículo") @PathVariable Integer id,
            @RequestBody VehicleRequest vehicleRequest) {
        log.info("PUT /vehicles/{}", id);
        try {
            return ResponseEntity.ok(vehicleService.updateById(id, vehicleRequest));
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Eliminar un vehículo por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Vehículo eliminado correctamente"),
            @ApiResponse(responseCode = "404", description = "Vehículo no encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteVehicle(
            @Parameter(description = "ID del vehículo") @PathVariable Integer id) {
        log.info("DELETE /vehicles/{}", id);
        try {
            vehicleService.deleteVehicle(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            log.error("Error: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

}
