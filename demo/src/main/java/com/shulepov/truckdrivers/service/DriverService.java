package com.shulepov.truckdrivers.service;

import com.shulepov.truckdrivers.entity.Driver;
import com.shulepov.truckdrivers.enums.DriverStatus;
import com.shulepov.truckdrivers.repository.DriverRepository;
import com.shulepov.truckdrivers.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <summary>
 * Сервис для управления водителями.
 */
@Service
@Transactional
public class DriverService {
    
    private final DriverRepository driverRepository;
    
    @Autowired
    public DriverService(DriverRepository driverRepository) {
        this.driverRepository = driverRepository;
    }
    
    @Transactional(readOnly = true)
    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public Driver getDriverById(Long id) {
        return driverRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Водитель с ID " + id + " не найден"));
    }
    
    public Driver createDriver(Driver driver) {
        validateDriverUniqueness(driver, null);
        return driverRepository.save(driver);
    }
    
    public Driver updateDriver(Long id, Driver driver) {
        Driver existingDriver = getDriverById(id);
        validateDriverUniqueness(driver, id);
        
        existingDriver.setSurname(driver.getSurname());
        existingDriver.setName(driver.getName());
        existingDriver.setMiddleName(driver.getMiddleName());
        existingDriver.setBirthDate(driver.getBirthDate());
        existingDriver.setPhoneNumber(driver.getPhoneNumber());
        existingDriver.setLicenseNumber(driver.getLicenseNumber());
        existingDriver.setDriverStatus(driver.getDriverStatus());
        
        return driverRepository.save(existingDriver);
    }
    
    public void deleteDriver(Long id) {
        Driver driver = getDriverById(id);
        
        if (driver.getTrips() != null && !driver.getTrips().isEmpty()) {
            throw new IllegalArgumentException("Нельзя удалить водителя с активными рейсами (найдено " + 
                driver.getTrips().size() + " рейс(ов))");
        }
        
        driverRepository.delete(driver);
    }
    
    private void validateDriverUniqueness(Driver driver, Long excludeId) {
        if (driverRepository.existsByLicenseNumber(driver.getLicenseNumber())) {
            Driver existing = driverRepository.findByLicenseNumber(driver.getLicenseNumber()).orElse(null);
            if (existing != null && (excludeId == null || !existing.getId().equals(excludeId))) {
                throw new IllegalArgumentException("Водитель с номером лицензии '" + 
                    driver.getLicenseNumber() + "' уже существует (ID: " + existing.getId() + ")");
            }
        }
        
        if (driverRepository.existsByPhoneNumber(driver.getPhoneNumber())) {
            Driver existing = driverRepository.findByPhoneNumber(driver.getPhoneNumber()).orElse(null);
            if (existing != null && (excludeId == null || !existing.getId().equals(excludeId))) {
                throw new IllegalArgumentException("Водитель с номером телефона '" + 
                    driver.getPhoneNumber() + "' уже существует (ID: " + existing.getId() + ")");
            }
        }
    }
    
    @Transactional(readOnly = true)
    public List<Driver> getDriversByStatus(DriverStatus status) {
        return driverRepository.findByDriverStatus(status);
    }
    
    @Transactional(readOnly = true)
    public List<Driver> searchDriversBySurname(String surname) {
        return driverRepository.findBySurnameContaining(surname);
    }
}