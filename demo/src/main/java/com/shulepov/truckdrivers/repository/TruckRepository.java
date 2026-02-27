package com.shulepov.truckdrivers.repository;

import com.shulepov.truckdrivers.entity.Truck;
import com.shulepov.truckdrivers.enums.TruckStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * <summary>
 * Репозиторий для работы с грузовиками.
 */
@Repository
public interface TruckRepository extends JpaRepository<Truck, Long> {
    
    boolean existsByPlateNumber(String plateNumber);
    List<Truck> findByTruckStatus(TruckStatus status);
}