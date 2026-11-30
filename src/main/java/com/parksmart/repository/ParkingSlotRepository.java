package com.parksmart.repository;

import com.parksmart.entity.ParkingSlot;
import com.parksmart.entity.SlotStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.Optional;

public interface ParkingSlotRepository
        extends JpaRepository<ParkingSlot, Long> {

    List<ParkingSlot> findByParkingLotId(Long parkingLotId);

    List<ParkingSlot> findByStatus(SlotStatus status);

    List<ParkingSlot> findByParkingLotIdAndStatus(
            Long parkingLotId,
            SlotStatus status
    );
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT p FROM ParkingSlot p WHERE p.id = :id")
    Optional<ParkingSlot> findByIdForUpdate(
        @Param("id") Long id);
}