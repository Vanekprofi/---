package com.shulepov.truckdrivers.service;

import com.shulepov.truckdrivers.entity.Cargo;
import com.shulepov.truckdrivers.enums.CargoStatus;
import com.shulepov.truckdrivers.repository.CargoRepository;
import com.shulepov.truckdrivers.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <summary>
 * Сервис для управления грузами.
 * </summary>
 * <author>Иван Шулепов, группа Ит-2</author>
 */
@Service
@Transactional
public class CargoService {
    
    private final CargoRepository cargoRepository;
    
    @Autowired
    public CargoService(CargoRepository cargoRepository) {
        this.cargoRepository = cargoRepository;
    }
    
    @Transactional(readOnly = true)
    public List<Cargo> getAllCargos() {
        return cargoRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public Cargo getCargoById(Long id) {
        return cargoRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Груз с ID " + id + " не найден"));
    }
    
    public Cargo createCargo(Cargo cargo) {
        return cargoRepository.save(cargo);
    }
    
    public Cargo updateCargo(Long id, Cargo cargo) {
        Cargo existingCargo = getCargoById(id);
        
        existingCargo.setDescription(cargo.getDescription());
        existingCargo.setWeightTons(cargo.getWeightTons());
        existingCargo.setSender(cargo.getSender());
        existingCargo.setReceiver(cargo.getReceiver());
        existingCargo.setCargoType(cargo.getCargoType());
        existingCargo.setCargoStatus(cargo.getCargoStatus());
        
        return cargoRepository.save(existingCargo);
    }
    
    public void deleteCargo(Long id) {
        Cargo cargo = getCargoById(id);
        
        if (cargo.getTrips() != null && !cargo.getTrips().isEmpty()) {
            throw new IllegalArgumentException("Нельзя удалить груз с активными рейсами (найдено " + 
                cargo.getTrips().size() + " рейс(ов))");
        }
        
        cargoRepository.delete(cargo);
    }
    
    @Transactional(readOnly = true)
    public List<Cargo> getCargosByStatus(CargoStatus status) {
        return cargoRepository.findByCargoStatus(status);
    }
}