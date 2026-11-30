package com.parksmart.repository;

import com.parksmart.entity.Booking;
import com.parksmart.entity.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

import java.time.LocalDateTime;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface BookingRepository
        extends JpaRepository<Booking, Long> {

    List<Booking> findByVehicleId(Long vehicleId);

    List<Booking> findByParkingSlotId(Long parkingSlotId);

    List<Booking> findByStatus(BookingStatus status);

    @Query("""
        SELECT COUNT(b) > 0
        FROM Booking b
        WHERE b.parkingSlot.id = :slotId
        AND b.status = :status
        AND b.startTime < :endTime
        AND b.endTime > :startTime
        """)
    boolean existsOverlappingBooking(
        @Param("slotId") Long slotId,
        @Param("startTime") LocalDateTime startTime,
        @Param("endTime") LocalDateTime endTime,
        @Param("status") BookingStatus status
    );
}