package com.shulepov.truckdrivers.service;

import com.shulepov.truckdrivers.entity.*;
import com.shulepov.truckdrivers.enums.TripStatus;
import com.shulepov.truckdrivers.repository.*;
import com.shulepov.truckdrivers.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <summary>
 * Сервис для управления рейсами.
 * </summary>
 * <author>Иван Шулепов, группа Ит-2</author>
 */
@Service
@Transactional
public class TripService {
    
    private final TripRepository tripRepository;
    private final DriverRepository driverRepository;
    private final TruckRepository truckRepository;
    private final CargoRepository cargoRepository;
    private final RouteRepository routeRepository;
    
    @Autowired
    public TripService(TripRepository tripRepository,
                      DriverRepository driverRepository,
                      TruckRepository truckRepository,
                      CargoRepository cargoRepository,
                      RouteRepository routeRepository) {
        this.tripRepository = tripRepository;
        this.driverRepository = driverRepository;
        this.truckRepository = truckRepository;
        this.cargoRepository = cargoRepository;
        this.routeRepository = routeRepository;
    }
    
    @Transactional(readOnly = true)
    public List<Trip> getAllTrips() {
        return tripRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public Trip getTripById(Long id) {
        return tripRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Рейс с ID " + id + " не найден"));
    }
    
    public Trip createTrip(Trip trip) {
        validateTripResources(trip);
        return tripRepository.save(trip);
    }
    
    public Trip updateTrip(Long id, Trip trip) {
        Trip existingTrip = getTripById(id);
        validateTripResources(trip);
        
        existingTrip.setDriver(trip.getDriver());
        existingTrip.setTruck(trip.getTruck());
        existingTrip.setCargo(trip.getCargo());
        existingTrip.setRoute(trip.getRoute());
        existingTrip.setDepartureDate(trip.getDepartureDate());
        existingTrip.setDepartureDateActual(trip.getDepartureDateActual());
        existingTrip.setArrivalDate(trip.getArrivalDate());
        existingTrip.setArrivalDateActual(trip.getArrivalDateActual());
        existingTrip.setTripStatus(trip.getTripStatus());
        
        return tripRepository.save(existingTrip);
    }
    
    public void deleteTrip(Long id) {
        Trip trip = getTripById(id);
        tripRepository.delete(trip);
    }
    
    private void validateTripResources(Trip trip) {
        if (trip.getDriver() == null || !driverRepository.existsById(trip.getDriver().getId())) {
            throw new IllegalArgumentException("Водитель не найден");
        }
        if (trip.getTruck() == null || !truckRepository.existsById(trip.getTruck().getId())) {
            throw new IllegalArgumentException("Грузовик не найден");
        }
        if (trip.getCargo() == null || !cargoRepository.existsById(trip.getCargo().getId())) {
            throw new IllegalArgumentException("Груз не найден");
        }
        if (trip.getRoute() == null || !routeRepository.existsById(trip.getRoute().getId())) {
            throw new IllegalArgumentException("Маршрут не найден");
        }
    }
    
    @Transactional(readOnly = true)
    public List<Trip> getTripsByStatus(TripStatus status) {
        return tripRepository.findByTripStatus(status);
    }
}   