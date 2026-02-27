package com.shulepov.truckdrivers.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "routes", schema = "truck_drivers")
public class Route {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    
    @NotBlank(message = "Пункт отправления обязателен")
    @Size(max = 100, message = "Пункт отправления не должен превышать 100 символов")
    @Column(name = "origin", nullable = false, length = 100)
    private String origin;
    
    @NotBlank(message = "Пункт назначения обязателен")
    @Size(max = 100, message = "Пункт назначения не должен превышать 100 символов")
    @Column(name = "destination", nullable = false, length = 100)
    private String destination;
    
    @OneToMany(mappedBy = "route", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Trip> trips = new ArrayList<>();
    
    public Route() {}
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
    public List<Trip> getTrips() { return trips; }
    public void setTrips(List<Trip> trips) { this.trips = trips; }
    
    @Transient
    public String getRouteDescription() {
        return origin + " → " + destination;
    }
}