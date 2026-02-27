package com.shulepov.truckdrivers.repository;

import com.shulepov.truckdrivers.entity.Trip;
import com.shulepov.truckdrivers.enums.TripStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * <summary>
 * Репозиторий для работы с рейсами.
 */
@Repository
public interface TripRepository extends JpaRepository<Trip, Long> {
    
    List<Trip> findByTripStatus(TripStatus status);
    List<Trip> findByDriverId(Long driverId);
    List<Trip> findByTruckId(Long truckId);
}