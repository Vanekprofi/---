package com.shulepov.truckdrivers.service;

import com.shulepov.truckdrivers.entity.Truck;
import com.shulepov.truckdrivers.enums.TruckStatus;
import com.shulepov.truckdrivers.repository.TruckRepository;
import com.shulepov.truckdrivers.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <summary>
 * Сервис для управления грузовиками.
 * </summary>
 * <author>Иван Шулепов, группа Ит-2</author>
 */
@Service
@Transactional
public class TruckService {
    
    private final TruckRepository truckRepository;
    
    @Autowired
    public TruckService(TruckRepository truckRepository) {
        this.truckRepository = truckRepository;
    }
    
    @Transactional(readOnly = true)
    public List<Truck> getAllTrucks() {
        return truckRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public Truck getTruckById(Long id) {
        return truckRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Грузовик с ID " + id + " не найден"));
    }
    
    public Truck createTruck(Truck truck) {
        validateTruckUniqueness(truck, null);
        return truckRepository.save(truck);
    }
    
    public Truck updateTruck(Long id, Truck truck) {
        Truck existingTruck = getTruckById(id);
        validateTruckUniqueness(truck, id);
        
        existingTruck.setBrand(truck.getBrand());
        existingTruck.setModel(truck.getModel());
        existingTruck.setYear(truck.getYear());
        existingTruck.setCapacityTons(truck.getCapacityTons());
        existingTruck.setPlateNumber(truck.getPlateNumber());
        existingTruck.setTruckStatus(truck.getTruckStatus());
        
        return truckRepository.save(existingTruck);
    }
    
    public void deleteTruck(Long id) {
        Truck truck = getTruckById(id);
        
        if (truck.getTrips() != null && !truck.getTrips().isEmpty()) {
            throw new IllegalArgumentException("Нельзя удалить грузовик с активными рейсами (найдено " + 
                truck.getTrips().size() + " рейс(ов))");
        }
        
        truckRepository.delete(truck);
    }
    
    private void validateTruckUniqueness(Truck truck, Long excludeId) {
        if (truckRepository.existsByPlateNumber(truck.getPlateNumber())) {
            Truck existing = truckRepository.findById(truckRepository.findAll().stream()
                .filter(t -> t.getPlateNumber().equals(truck.getPlateNumber()))
                .findFirst().orElseThrow(() -> new ResourceNotFoundException("")).getId()).orElse(null);
            if (existing != null && (excludeId == null || !existing.getId().equals(excludeId))) {
                throw new IllegalArgumentException("Грузовик с номерным знаком '" + 
                    truck.getPlateNumber() + "' уже существует (ID: " + existing.getId() + ")");
            }
        }
    }
    
    @Transactional(readOnly = true)
    public List<Truck> getTrucksByStatus(TruckStatus status) {
        return truckRepository.findByTruckStatus(status);
    }
}