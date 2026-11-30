package com.parksmart.service;

import com.parksmart.entity.Vehicle;
import com.parksmart.repository.VehicleRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    // Register a new vehicle
    public Vehicle registerVehicle(Vehicle vehicle) {

        if (vehicle.getRegistrationNumber() == null
                || vehicle.getRegistrationNumber().isBlank()) {
            throw new IllegalArgumentException(
                    "Registration number is required");
        }

        String registrationNumber =
                vehicle.getRegistrationNumber()
                        .trim()
                        .toUpperCase();

        vehicle.setRegistrationNumber(registrationNumber);

        if (vehicle.getVehicleType() == null) {
            throw new IllegalArgumentException(
                    "Vehicle type is required");
        }

        if (vehicleRepository.existsByRegistrationNumber(
                registrationNumber)) {
            throw new IllegalArgumentException(
                    "Vehicle is already registered");
        }

        return vehicleRepository.save(vehicle);
    }

    // Get all vehicles
    @Transactional(readOnly = true)
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    // Get vehicle by ID
    @Transactional(readOnly = true)
    public Vehicle getVehicleById(Long id) {

        return vehicleRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Vehicle not found with ID: " + id));
    }

    // Find vehicle by registration number
    @Transactional(readOnly = true)
    public Vehicle getVehicleByRegistrationNumber(
            String registrationNumber) {

        return vehicleRepository
                .findByRegistrationNumber(
                        registrationNumber.trim().toUpperCase())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Vehicle not found"));
    }
}