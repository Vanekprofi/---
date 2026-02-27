package com.shulepov.truckdrivers.controller;

import com.shulepov.truckdrivers.entity.Driver;
import com.shulepov.truckdrivers.enums.DriverStatus;
import com.shulepov.truckdrivers.service.DriverService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/drivers")
public class DriverController {
    
    private final DriverService driverService;
    
    @Autowired
    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }
    
    @GetMapping
    public String listDrivers(@RequestParam(required = false, name = "surname") String surname, Model model) {
        List<Driver> drivers;
        
        if (surname != null && !surname.trim().isEmpty()) {
            drivers = driverService.searchDriversBySurname(surname.trim());
            model.addAttribute("searchQuery", surname.trim());
        } else {
            drivers = driverService.getAllDrivers();
        }
        
        model.addAttribute("drivers", drivers);
        model.addAttribute("statuses", DriverStatus.values());
        model.addAttribute("page", "drivers");
        return "drivers/list";
    }
    
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("driver", new Driver());
        model.addAttribute("statuses", DriverStatus.values());
        model.addAttribute("actionUrl", "/drivers");
        model.addAttribute("isEdit", false);
        model.addAttribute("page", "drivers");
        return "drivers/form";
    }
    
    @PostMapping
    public String createDriver(@Valid @ModelAttribute("driver") Driver driver,
                              BindingResult bindingResult,
                              Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("statuses", DriverStatus.values());
            model.addAttribute("actionUrl", "/drivers");
            model.addAttribute("isEdit", false);
            model.addAttribute("page", "drivers");
            return "drivers/form";
        }
        
        try {
            driverService.createDriver(driver);
            return "redirect:/drivers?success=created";
        } catch (IllegalArgumentException e) {
            bindingResult.rejectValue("licenseNumber", "error.unique", e.getMessage());
            model.addAttribute("statuses", DriverStatus.values());
            model.addAttribute("actionUrl", "/drivers");
            model.addAttribute("isEdit", false);
            model.addAttribute("page", "drivers");
            return "drivers/form";
        }
    }
    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Driver driver = driverService.getDriverById(id);
        model.addAttribute("driver", driver);
        model.addAttribute("statuses", DriverStatus.values());
        model.addAttribute("actionUrl", "/drivers/" + id);
        model.addAttribute("isEdit", true);
        model.addAttribute("page", "drivers");
        return "drivers/form";
    }
    
    @PostMapping("/{id}")
    public String updateDriver(@PathVariable("id") Long id,
                              @Valid @ModelAttribute("driver") Driver driver,
                              BindingResult bindingResult,
                              Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("statuses", DriverStatus.values());
            model.addAttribute("actionUrl", "/drivers/" + id);
            model.addAttribute("isEdit", true);
            model.addAttribute("page", "drivers");
            return "drivers/form";
        }
        
        try {
            driverService.updateDriver(id, driver);
            return "redirect:/drivers?success=updated";
        } catch (IllegalArgumentException e) {
            bindingResult.rejectValue("licenseNumber", "error.unique", e.getMessage());
            model.addAttribute("statuses", DriverStatus.values());
            model.addAttribute("actionUrl", "/drivers/" + id);
            model.addAttribute("isEdit", true);
            model.addAttribute("page", "drivers");
            return "drivers/form";
        }
    }
    
    @GetMapping("/delete/{id}")
    public String deleteDriver(@PathVariable("id") Long id, Model model) {
        try {
            driverService.deleteDriver(id);
            return "redirect:/drivers?success=deleted";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("drivers", driverService.getAllDrivers());
            model.addAttribute("statuses", DriverStatus.values());
            model.addAttribute("page", "drivers");
            return "drivers/list";
        }
    }
}