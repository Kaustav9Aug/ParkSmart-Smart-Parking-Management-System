package com.parksmart.service;

import com.parksmart.entity.ParkingLot;
import com.parksmart.entity.ParkingSlot;
import com.parksmart.entity.SlotStatus;
import com.parksmart.repository.ParkingLotRepository;
import com.parksmart.repository.ParkingSlotRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ParkingSlotService {

    private final ParkingSlotRepository parkingSlotRepository;
    private final ParkingLotRepository parkingLotRepository;

    public ParkingSlotService(
            ParkingSlotRepository parkingSlotRepository,
            ParkingLotRepository parkingLotRepository) {

        this.parkingSlotRepository = parkingSlotRepository;
        this.parkingLotRepository = parkingLotRepository;
    }

    // Create a parking slot
    public ParkingSlot createSlot(
            Long parkingLotId, String slotNumber) {

        ParkingLot parkingLot = parkingLotRepository
                .findById(parkingLotId)
                .orElseThrow(() ->
                        new RuntimeException("Parking lot not found"));

        if (!parkingLot.isActive()) {
            throw new IllegalStateException(
                    "Cannot add slots to an inactive parking lot");
        }

        List<ParkingSlot> existingSlots =
                parkingSlotRepository.findByParkingLotId(parkingLotId);

        if (existingSlots.size() >= parkingLot.getTotalSlots()) {
            throw new IllegalStateException(
                    "Parking lot has reached its slot capacity");
        }

        boolean duplicate = existingSlots.stream()
                .anyMatch(slot ->
                        slot.getSlotNumber().equalsIgnoreCase(slotNumber));

        if (duplicate) {
            throw new IllegalArgumentException(
                    "Slot number already exists");
        }

        if (slotNumber == null || slotNumber.isBlank()) {
            throw new IllegalArgumentException(
                    "Slot number cannot be empty");
        }

        ParkingSlot slot = new ParkingSlot(slotNumber, parkingLot);

        return parkingSlotRepository.save(slot);
    }

    // Get all slots
    @Transactional(readOnly = true)
    public List<ParkingSlot> getAllSlots() {
        return parkingSlotRepository.findAll();
    }

    // Get slots belonging to a parking lot
    @Transactional(readOnly = true)
    public List<ParkingSlot> getSlotsByParkingLot(Long parkingLotId) {

        if (!parkingLotRepository.existsById(parkingLotId)) {
            throw new RuntimeException("Parking lot not found");
        }

        return parkingSlotRepository.findByParkingLotId(parkingLotId);
    }

    // Get available slots
    @Transactional(readOnly = true)
    public List<ParkingSlot> getAvailableSlots(Long parkingLotId) {

        return parkingSlotRepository
                .findByParkingLotIdAndStatus(
                        parkingLotId,
                        SlotStatus.AVAILABLE
                );
    }

    // Update slot status
    public ParkingSlot updateSlotStatus(
            Long slotId, SlotStatus status) {

        ParkingSlot slot = parkingSlotRepository.findById(slotId)
                .orElseThrow(() ->
                        new RuntimeException("Parking slot not found"));

        if (status == null) {
            throw new IllegalArgumentException(
                    "Slot status cannot be null");
        }

        slot.setStatus(status);

        return parkingSlotRepository.save(slot);
    }
}