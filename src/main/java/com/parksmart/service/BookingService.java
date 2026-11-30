package com.parksmart.service;

import com.parksmart.entity.*;
import com.parksmart.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class BookingService {

    private final BookingRepository bookingRepository;
    private final ParkingSlotRepository parkingSlotRepository;
    private final VehicleRepository vehicleRepository;

    public BookingService(
            BookingRepository bookingRepository,
            ParkingSlotRepository parkingSlotRepository,
            VehicleRepository vehicleRepository) {

        this.bookingRepository = bookingRepository;
        this.parkingSlotRepository = parkingSlotRepository;
        this.vehicleRepository = vehicleRepository;
    }

    // Create a booking
    public Booking createBooking(
            Long vehicleId,
            Long slotId,
            LocalDateTime startTime,
            LocalDateTime endTime) {

        // Validate booking time
        if (startTime == null || endTime == null) {
            throw new IllegalArgumentException(
                    "Booking times are required");
        }

        if (!startTime.isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException(
                    "Booking must start in the future");
        }

        if (!endTime.isAfter(startTime)) {
            throw new IllegalArgumentException(
                    "End time must be after start time");
        }

        // Find vehicle
        Vehicle vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() ->
                        new RuntimeException("Vehicle not found"));

        // Lock parking slot
        ParkingSlot slot = parkingSlotRepository
                .findByIdForUpdate(slotId)
                .orElseThrow(() ->
                        new RuntimeException("Parking slot not found"));

        if (!slot.getParkingLot().isActive()) {
            throw new IllegalStateException(
                    "Parking lot is inactive");
        }

        if (slot.getStatus() != SlotStatus.AVAILABLE) {
            throw new IllegalStateException(
                    "Parking slot is not available");
        }

        // Check overlapping reservations
        boolean alreadyBooked =
                bookingRepository.existsOverlappingBooking(
                        slotId,
                        startTime,
                        endTime,
                        BookingStatus.CONFIRMED
                );

        if (alreadyBooked) {
            throw new IllegalStateException(
                    "Parking slot is already booked for this time");
        }

        // Create booking
        Booking booking = new Booking(
                vehicle,
                slot,
                startTime,
                endTime
        );

        return bookingRepository.save(booking);
    }

    // Get all bookings
    @Transactional(readOnly = true)
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // Get booking by ID
    @Transactional(readOnly = true)
    public Booking getBookingById(Long id) {

        return bookingRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Booking not found"));
    }

    // Get bookings for a vehicle
    @Transactional(readOnly = true)
    public List<Booking> getBookingsByVehicle(Long vehicleId) {

        if (!vehicleRepository.existsById(vehicleId)) {
            throw new RuntimeException("Vehicle not found");
        }

        return bookingRepository.findByVehicleId(vehicleId);
    }

    // Cancel booking
    public Booking cancelBooking(Long id) {

        Booking booking = getBookingById(id);

        if (booking.getStatus() != BookingStatus.CONFIRMED) {
            throw new IllegalStateException(
                    "Only confirmed bookings can be cancelled");
        }

        booking.setStatus(BookingStatus.CANCELLED);

        return bookingRepository.save(booking);
    }

    // Complete booking
    public Booking completeBooking(Long id) {

        Booking booking = getBookingById(id);

        if (booking.getStatus() != BookingStatus.CONFIRMED) {
            throw new IllegalStateException(
                    "Only confirmed bookings can be completed");
        }

        if (LocalDateTime.now().isBefore(booking.getEndTime())) {
            throw new IllegalStateException(
                    "Booking end time has not been reached");
        }

        booking.setStatus(BookingStatus.COMPLETED);

        return bookingRepository.save(booking);
    }
}