package com.shulepov.truckdrivers.repository;

import com.shulepov.truckdrivers.entity.Cargo;
import com.shulepov.truckdrivers.enums.CargoStatus;
import com.shulepov.truckdrivers.enums.CargoType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * <summary>
 * Репозиторий для работы с грузами.
 */
@Repository
public interface CargoRepository extends JpaRepository<Cargo, Long> {
    
    List<Cargo> findByCargoStatus(CargoStatus status);
    List<Cargo> findByCargoType(CargoType type);
}