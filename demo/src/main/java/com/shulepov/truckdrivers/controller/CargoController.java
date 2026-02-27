package com.shulepov.truckdrivers.controller;

import com.shulepov.truckdrivers.entity.Cargo;
import com.shulepov.truckdrivers.enums.CargoStatus;
import com.shulepov.truckdrivers.enums.CargoType;
import com.shulepov.truckdrivers.service.CargoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/cargos")
public class CargoController {
    
    private final CargoService cargoService;
    
    @Autowired
    public CargoController(CargoService cargoService) {
        this.cargoService = cargoService;
    }
    
    @GetMapping
    public String listCargos(@RequestParam(required = false, name = "status") String status, Model model) {
        List<Cargo> cargos;
        
        if (status != null && !status.trim().isEmpty()) {
            try {
                CargoStatus cargoStatus = CargoStatus.valueOf(status);
                cargos = cargoService.getCargosByStatus(cargoStatus);
                model.addAttribute("filterStatus", status);
            } catch (IllegalArgumentException e) {
                cargos = cargoService.getAllCargos();
            }
        } else {
            cargos = cargoService.getAllCargos();
        }
        
        model.addAttribute("cargos", cargos);
        model.addAttribute("statuses", CargoStatus.values());
        model.addAttribute("types", CargoType.values());
        model.addAttribute("page", "cargos");
        return "cargos/list";
    }
    
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("cargo", new Cargo());
        model.addAttribute("statuses", CargoStatus.values());
        model.addAttribute("types", CargoType.values());
        model.addAttribute("actionUrl", "/cargos");
        model.addAttribute("isEdit", false);
        model.addAttribute("page", "cargos");
        return "cargos/form";
    }
    
    @PostMapping
    public String createCargo(@Valid @ModelAttribute("cargo") Cargo cargo,
                             BindingResult bindingResult,
                             Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("statuses", CargoStatus.values());
            model.addAttribute("types", CargoType.values());
            model.addAttribute("actionUrl", "/cargos");
            model.addAttribute("isEdit", false);
            model.addAttribute("page", "cargos");
            return "cargos/form";
        }
        
        try {
            cargoService.createCargo(cargo);
            return "redirect:/cargos?success=created";
        } catch (Exception e) {
            bindingResult.rejectValue("description", "error.create", e.getMessage());
            model.addAttribute("statuses", CargoStatus.values());
            model.addAttribute("types", CargoType.values());
            model.addAttribute("actionUrl", "/cargos");
            model.addAttribute("isEdit", false);
            model.addAttribute("page", "cargos");
            return "cargos/form";
        }
    }
    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Cargo cargo = cargoService.getCargoById(id);
        model.addAttribute("cargo", cargo);
        model.addAttribute("statuses", CargoStatus.values());
        model.addAttribute("types", CargoType.values());
        model.addAttribute("actionUrl", "/cargos/" + id);
        model.addAttribute("isEdit", true);
        model.addAttribute("page", "cargos");
        return "cargos/form";
    }
    
    @PostMapping("/{id}")
    public String updateCargo(@PathVariable("id") Long id,
                             @Valid @ModelAttribute("cargo") Cargo cargo,
                             BindingResult bindingResult,
                             Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("statuses", CargoStatus.values());
            model.addAttribute("types", CargoType.values());
            model.addAttribute("actionUrl", "/cargos/" + id);
            model.addAttribute("isEdit", true);
            model.addAttribute("page", "cargos");
            return "cargos/form";
        }
        
        try {
            cargoService.updateCargo(id, cargo);
            return "redirect:/cargos?success=updated";
        } catch (Exception e) {
            bindingResult.rejectValue("description", "error.update", e.getMessage());
            model.addAttribute("statuses", CargoStatus.values());
            model.addAttribute("types", CargoType.values());
            model.addAttribute("actionUrl", "/cargos/" + id);
            model.addAttribute("isEdit", true);
            model.addAttribute("page", "cargos");
            return "cargos/form";
        }
    }
    
    @GetMapping("/delete/{id}")
    public String deleteCargo(@PathVariable("id") Long id, Model model) {
        try {
            cargoService.deleteCargo(id);
            return "redirect:/cargos?success=deleted";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("cargos", cargoService.getAllCargos());
            model.addAttribute("statuses", CargoStatus.values());
            model.addAttribute("types", CargoType.values());
            model.addAttribute("page", "cargos");
            return "cargos/list";
        }
    }
}