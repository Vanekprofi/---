package com.shulepov.truckdrivers.service;

import com.shulepov.truckdrivers.entity.Route;
import com.shulepov.truckdrivers.repository.RouteRepository;
import com.shulepov.truckdrivers.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <summary>
 * Сервис для управления маршрутами.
 */
@Service
@Transactional
public class RouteService {
    
    private final RouteRepository routeRepository;
    
    @Autowired
    public RouteService(RouteRepository routeRepository) {
        this.routeRepository = routeRepository;
    }
    
    @Transactional(readOnly = true)
    public List<Route> getAllRoutes() {
        return routeRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public Route getRouteById(Long id) {
        return routeRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Маршрут с ID " + id + " не найден"));
    }
    
    public Route createRoute(Route route) {
        return routeRepository.save(route);
    }
    
    public Route updateRoute(Long id, Route route) {
        Route existingRoute = getRouteById(id);
        
        existingRoute.setOrigin(route.getOrigin());
        existingRoute.setDestination(route.getDestination());
        
        return routeRepository.save(existingRoute);
    }
    
    public void deleteRoute(Long id) {
        Route route = getRouteById(id);
        
        if (route.getTrips() != null && !route.getTrips().isEmpty()) {
            throw new IllegalArgumentException("Нельзя удалить маршрут с активными рейсами (найдено " + 
                route.getTrips().size() + " рейс(ов))");
        }
        
        routeRepository.delete(route);
    }
}