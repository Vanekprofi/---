package com.shulepov.truckdrivers.controller;

import com.shulepov.truckdrivers.entity.*;
import com.shulepov.truckdrivers.enums.TripStatus;
import com.shulepov.truckdrivers.service.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/trips")
public class TripController {
    
    private final TripService tripService;
    private final DriverService driverService;
    private final TruckService truckService;
    private final CargoService cargoService;
    private final RouteService routeService;
    
    @Autowired
    public TripController(TripService tripService,
                         DriverService driverService,
                         TruckService truckService,
                         CargoService cargoService,
                         RouteService routeService) {
        this.tripService = tripService;
        this.driverService = driverService;
        this.truckService = truckService;
        this.cargoService = cargoService;
        this.routeService = routeService;
    }
    
    @GetMapping
    public String listTrips(@RequestParam(required = false, name = "status") String status, Model model) {
        List<Trip> trips;
        
        if (status != null && !status.trim().isEmpty()) {
            try {
                TripStatus tripStatus = TripStatus.valueOf(status);
                trips = tripService.getTripsByStatus(tripStatus);
                model.addAttribute("filterStatus", status);
            } catch (IllegalArgumentException e) {
                trips = tripService.getAllTrips();
            }
        } else {
            trips = tripService.getAllTrips();
        }
        
        model.addAttribute("trips", trips);
        model.addAttribute("statuses", TripStatus.values());
        model.addAttribute("page", "trips");
        return "trips/list";
    }
    
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        Trip trip = new Trip();
        trip.setDepartureDate(LocalDate.now());
        trip.setArrivalDate(LocalDate.now().plusDays(5));
        trip.setTripStatus(TripStatus.Запланирован);
        
        model.addAttribute("trip", trip);
        model.addAttribute("drivers", driverService.getAllDrivers());
        model.addAttribute("trucks", truckService.getAllTrucks());
        model.addAttribute("cargos", cargoService.getAllCargos());
        model.addAttribute("routes", routeService.getAllRoutes());
        model.addAttribute("statuses", TripStatus.values());
        model.addAttribute("actionUrl", "/trips");
        model.addAttribute("isEdit", false);
        model.addAttribute("page", "trips");
        return "trips/form";
    }
    
    @PostMapping
    public String createTrip(@Valid @ModelAttribute("trip") Trip trip,
                            BindingResult bindingResult,
                            Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("drivers", driverService.getAllDrivers());
            model.addAttribute("trucks", truckService.getAllTrucks());
            model.addAttribute("cargos", cargoService.getAllCargos());
            model.addAttribute("routes", routeService.getAllRoutes());
            model.addAttribute("statuses", TripStatus.values());
            model.addAttribute("actionUrl", "/trips");
            model.addAttribute("isEdit", false);
            model.addAttribute("page", "trips");
            return "trips/form";
        }
        
        try {
            trip.setDriver(driverService.getDriverById(trip.getDriver().getId()));
            trip.setTruck(truckService.getTruckById(trip.getTruck().getId()));
            trip.setCargo(cargoService.getCargoById(trip.getCargo().getId()));
            trip.setRoute(routeService.getRouteById(trip.getRoute().getId()));
            
            tripService.createTrip(trip);
            return "redirect:/trips?success=created";
        } catch (Exception e) {
            bindingResult.rejectValue("driver", "error.create", e.getMessage());
            model.addAttribute("drivers", driverService.getAllDrivers());
            model.addAttribute("trucks", truckService.getAllTrucks());
            model.addAttribute("cargos", cargoService.getAllCargos());
            model.addAttribute("routes", routeService.getAllRoutes());
            model.addAttribute("statuses", TripStatus.values());
            model.addAttribute("actionUrl", "/trips");
            model.addAttribute("isEdit", false);
            model.addAttribute("page", "trips");
            return "trips/form";
        }
    }
    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Trip trip = tripService.getTripById(id);
        model.addAttribute("trip", trip);
        model.addAttribute("drivers", driverService.getAllDrivers());
        model.addAttribute("trucks", truckService.getAllTrucks());
        model.addAttribute("cargos", cargoService.getAllCargos());
        model.addAttribute("routes", routeService.getAllRoutes());
        model.addAttribute("statuses", TripStatus.values());
        model.addAttribute("actionUrl", "/trips/" + id);
        model.addAttribute("isEdit", true);
        model.addAttribute("page", "trips");
        return "trips/form";
    }
    
    @PostMapping("/{id}")
    public String updateTrip(@PathVariable("id") Long id,
                            @Valid @ModelAttribute("trip") Trip trip,
                            BindingResult bindingResult,
                            Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("drivers", driverService.getAllDrivers());
            model.addAttribute("trucks", truckService.getAllTrucks());
            model.addAttribute("cargos", cargoService.getAllCargos());
            model.addAttribute("routes", routeService.getAllRoutes());
            model.addAttribute("statuses", TripStatus.values());
            model.addAttribute("actionUrl", "/trips/" + id);
            model.addAttribute("isEdit", true);
            model.addAttribute("page", "trips");
            return "trips/form";
        }
        
        try {
            trip.setDriver(driverService.getDriverById(trip.getDriver().getId()));
            trip.setTruck(truckService.getTruckById(trip.getTruck().getId()));
            trip.setCargo(cargoService.getCargoById(trip.getCargo().getId()));
            trip.setRoute(routeService.getRouteById(trip.getRoute().getId()));
            
            tripService.updateTrip(id, trip);
            return "redirect:/trips?success=updated";
        } catch (Exception e) {
            bindingResult.rejectValue("driver", "error.update", e.getMessage());
            model.addAttribute("drivers", driverService.getAllDrivers());
            model.addAttribute("trucks", truckService.getAllTrucks());
            model.addAttribute("cargos", cargoService.getAllCargos());
            model.addAttribute("routes", routeService.getAllRoutes());
            model.addAttribute("statuses", TripStatus.values());
            model.addAttribute("actionUrl", "/trips/" + id);
            model.addAttribute("isEdit", true);
            model.addAttribute("page", "trips");
            return "trips/form";
        }
    }
    
    @GetMapping("/delete/{id}")
    public String deleteTrip(@PathVariable("id") Long id, Model model) {
        try {
            tripService.deleteTrip(id);
            return "redirect:/trips?success=deleted";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("trips", tripService.getAllTrips());
            model.addAttribute("statuses", TripStatus.values());
            model.addAttribute("page", "trips");
            return "trips/list";
        }
    }
}