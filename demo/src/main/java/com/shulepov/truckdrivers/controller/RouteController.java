package com.shulepov.truckdrivers.controller;

import com.shulepov.truckdrivers.entity.Route;
import com.shulepov.truckdrivers.service.RouteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/routes")
public class RouteController {
    
    private final RouteService routeService;
    
    @Autowired
    public RouteController(RouteService routeService) {
        this.routeService = routeService;
    }
    
    @GetMapping
    public String listRoutes(Model model) {
        List<Route> routes = routeService.getAllRoutes();
        model.addAttribute("routes", routes);
        model.addAttribute("page", "routes");
        return "routes/list";
    }
    
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("route", new Route());
        model.addAttribute("actionUrl", "/routes");
        model.addAttribute("isEdit", false);
        model.addAttribute("page", "routes");
        return "routes/form";
    }
    
    @PostMapping
    public String createRoute(@Valid @ModelAttribute("route") Route route,
                             BindingResult bindingResult,
                             Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("actionUrl", "/routes");
            model.addAttribute("isEdit", false);
            model.addAttribute("page", "routes");
            return "routes/form";
        }
        
        try {
            routeService.createRoute(route);
            return "redirect:/routes?success=created";
        } catch (Exception e) {
            bindingResult.rejectValue("origin", "error.create", e.getMessage());
            model.addAttribute("actionUrl", "/routes");
            model.addAttribute("isEdit", false);
            model.addAttribute("page", "routes");
            return "routes/form";
        }
    }
    
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Route route = routeService.getRouteById(id);
        model.addAttribute("route", route);
        model.addAttribute("actionUrl", "/routes/" + id);
        model.addAttribute("isEdit", true);
        model.addAttribute("page", "routes");
        return "routes/form";
    }
    
    @PostMapping("/{id}")
    public String updateRoute(@PathVariable("id") Long id,
                             @Valid @ModelAttribute("route") Route route,
                             BindingResult bindingResult,
                             Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("actionUrl", "/routes/" + id);
            model.addAttribute("isEdit", true);
            model.addAttribute("page", "routes");
            return "routes/form";
        }
        
        try {
            routeService.updateRoute(id, route);
            return "redirect:/routes?success=updated";
        } catch (Exception e) {
            bindingResult.rejectValue("origin", "error.update", e.getMessage());
            model.addAttribute("actionUrl", "/routes/" + id);
            model.addAttribute("isEdit", true);
            model.addAttribute("page", "routes");
            return "routes/form";
        }
    }
    
    @GetMapping("/delete/{id}")
    public String deleteRoute(@PathVariable("id") Long id, Model model) {
        try {
            routeService.deleteRoute(id);
            return "redirect:/routes?success=deleted";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("routes", routeService.getAllRoutes());
            model.addAttribute("page", "routes");
            return "routes/list";
        }
    }
}