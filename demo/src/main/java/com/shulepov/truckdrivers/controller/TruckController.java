package com.shulepov.truckdrivers.controller;

import com.shulepov.truckdrivers.entity.Truck;
import com.shulepov.truckdrivers.enums.TruckStatus;
import com.shulepov.truckdrivers.service.TruckService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/trucks")
public class TruckController {
    
    private final TruckService truckService;
    
    @Autowired
    public TruckController(TruckService truckService) {
        this.truckService = truckService;
    }
    
    @GetMapping
    public String listTrucks(Model model) {
        List<Truck> trucks = truckService.getAllTrucks();
        model.addAttribute("trucks", trucks);
        model.addAttribute("statuses", TruckStatus.values());
        model.addAttribute("page", "trucks");
        return "trucks/list";
    }
    
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("truck", new Truck());
        model.addAttribute("statuses", TruckStatus.values());
        model.addAttribute("actionUrl", "/trucks");
        model.addAttribute("isEdit", false);
        model.addAttribute("page", "trucks");
        return "trucks/form";
    }
    
    @PostMapping
    public String createTruck(@Valid @ModelAttribute("truck") Truck truck,
                             BindingResult bindingResult,
                             Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("statuses", TruckStatus.values());
            model.addAttribute("actionUrl", "/trucks");
            model.addAttribute("isEdit", false);
            model.addAttribute("page", "trucks");
            return "trucks/form";
        }
        
        try {
            truckService.createTruck(truck);
            return "redirect:/trucks?success=created";
        } catch (IllegalArgumentException e) {
            bindingResult.rejectValue("plateNumber", "error.unique", e.getMessage());
            model.addAttribute("statuses", TruckStatus.values());
            model.addAttribute("actionUrl", "/trucks");
            model.addAttribute("isEdit", false);
            model.addAttribute("page", "trucks");
            return "trucks/form";
        }
    }
    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Truck truck = truckService.getTruckById(id);
        model.addAttribute("truck", truck);
        model.addAttribute("statuses", TruckStatus.values());
        model.addAttribute("actionUrl", "/trucks/" + id);
        model.addAttribute("isEdit", true);
        model.addAttribute("page", "trucks");
        return "trucks/form";
    }
    
    @PostMapping("/{id}")
    public String updateTruck(@PathVariable("id") Long id,
                             @Valid @ModelAttribute("truck") Truck truck,
                             BindingResult bindingResult,
                             Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("statuses", TruckStatus.values());
            model.addAttribute("actionUrl", "/trucks/" + id);
            model.addAttribute("isEdit", true);
            model.addAttribute("page", "trucks");
            return "trucks/form";
        }
        
        try {
            truckService.updateTruck(id, truck);
            return "redirect:/trucks?success=updated";
        } catch (IllegalArgumentException e) {
            bindingResult.rejectValue("plateNumber", "error.unique", e.getMessage());
            model.addAttribute("statuses", TruckStatus.values());
            model.addAttribute("actionUrl", "/trucks/" + id);
            model.addAttribute("isEdit", true);
            model.addAttribute("page", "trucks");
            return "trucks/form";
        }
    }
    
    @GetMapping("/delete/{id}")
    public String deleteTruck(@PathVariable("id") Long id, Model model) {
        try {
            truckService.deleteTruck(id);
            return "redirect:/trucks?success=deleted";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("trucks", truckService.getAllTrucks());
            model.addAttribute("statuses", TruckStatus.values());
            model.addAttribute("page", "trucks");
            return "trucks/list";
        }
    }
}