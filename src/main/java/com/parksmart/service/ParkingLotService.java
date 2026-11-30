package com.parksmart.service;

import com.parksmart.entity.ParkingLot;
import com.parksmart.repository.ParkingLotRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ParkingLotService {

    private final ParkingLotRepository parkingLotRepository;

    public ParkingLotService(
            ParkingLotRepository parkingLotRepository) {
        this.parkingLotRepository = parkingLotRepository;
    }

    // Create parking lot
    public ParkingLot createParkingLot(ParkingLot parkingLot) {

        if (parkingLot.getTotalSlots() == null
                || parkingLot.getTotalSlots() <= 0) {
            throw new IllegalArgumentException(
                    "Total slots must be greater than zero"
            );
        }

        parkingLot.setActive(true);

        return parkingLotRepository.save(parkingLot);
    }

    // Get all parking lots
    @Transactional(readOnly = true)
    public List<ParkingLot> getAllParkingLots() {
        return parkingLotRepository.findAll();
    }

    // Get parking lot by ID
    @Transactional(readOnly = true)
    public ParkingLot getParkingLotById(Long id) {

        return parkingLotRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Parking lot not found with ID: " + id
                        )
                );
    }

    // Update parking lot
    public ParkingLot updateParkingLot(
            Long id, ParkingLot updatedLot) {

        ParkingLot existingLot = getParkingLotById(id);

        if (updatedLot.getTotalSlots() == null
                || updatedLot.getTotalSlots() <= 0) {
            throw new IllegalArgumentException(
                    "Total slots must be greater than zero"
            );
        }

        existingLot.setName(updatedLot.getName());
        existingLot.setAddress(updatedLot.getAddress());
        existingLot.setTotalSlots(updatedLot.getTotalSlots());

        return parkingLotRepository.save(existingLot);
    }

    // Deactivate parking lot
    public ParkingLot deactivateParkingLot(Long id) {

        ParkingLot parkingLot = getParkingLotById(id);

        parkingLot.setActive(false);

        return parkingLotRepository.save(parkingLot);
    }
}