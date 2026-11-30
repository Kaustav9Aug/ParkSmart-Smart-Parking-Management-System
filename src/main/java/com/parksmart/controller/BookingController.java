package com.parksmart.controller;

import com.parksmart.entity.Booking;
import com.parksmart.service.BookingService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    // Create a booking
    @PostMapping
    public Booking createBooking(
            @RequestParam Long vehicleId,
            @RequestParam Long slotId,
            @RequestParam LocalDateTime startTime,
            @RequestParam LocalDateTime endTime) {

        return bookingService.createBooking(
                vehicleId, slotId, startTime, endTime);
    }

    // Get all bookings
    @GetMapping
    public List<Booking> getAllBookings() {
        return bookingService.getAllBookings();
    }

    // Get booking by ID
    @GetMapping("/{id}")
    public Booking getBookingById(@PathVariable Long id) {
        return bookingService.getById(id);
    }

    // Get bookings for a vehicle
    @GetMapping("/vehicle/{vehicleId}")
    public List<Booking> getBookingsByVehicle(
            @PathVariable Long vehicleId) {
        return bookingService.getBookingsByVehicle(vehicleId);
    }

    // Cancel a booking
    @PatchMapping("/{id}/cancel")
    public Booking cancelBooking(@PathVariable Long id) {
        return bookingService.cancelBooking(id);
    }

    // Complete a booking
    @PatchMapping("/{id}/complete")
    public Booking completeBooking(@PathVariable Long id) {
        return bookingService.completeBooking(id);
    }
}