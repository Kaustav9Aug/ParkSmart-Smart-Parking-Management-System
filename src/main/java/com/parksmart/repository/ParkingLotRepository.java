package com.parksmart.repository;

import com.parksmart.entity.ParkingLot;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParkingLotRepository
        extends JpaRepository<ParkingLot, Long> {
}