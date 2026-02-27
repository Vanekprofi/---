package com.shulepov.truckdrivers.entity;

import com.shulepov.truckdrivers.enums.TripStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

@Entity
@Table(name = "trips", schema = "truck_drivers")
public class Trip {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "driver_id", nullable = false, foreignKey = @ForeignKey(name = "fk_trip_driver"))
    private Driver driver;
    
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "truck_id", nullable = false, foreignKey = @ForeignKey(name = "fk_trip_truck"))
    private Truck truck;
    
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cargo_id", nullable = false, foreignKey = @ForeignKey(name = "fk_trip_cargo"))
    private Cargo cargo;
    
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "route_id", nullable = false, foreignKey = @ForeignKey(name = "fk_trip_route"))
    private Route route;
    
    @NotNull(message = "Дата отправления обязательна")
    @Column(name = "departure_date", nullable = false)
    private LocalDate departureDate;
    
    @Column(name = "departure_date_actual")
    private LocalDate departureDateActual;
    
    @NotNull(message = "Дата прибытия обязательна")
    @Column(name = "arrival_date", nullable = false)
    private LocalDate arrivalDate;
    
    @Column(name = "arrival_date_actual")
    private LocalDate arrivalDateActual;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "trip_status", nullable = false)
    private TripStatus tripStatus;
    
    public Trip() {}
    
    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Driver getDriver() { return driver; }
    public void setDriver(Driver driver) { this.driver = driver; }
    public Truck getTruck() { return truck; }
    public void setTruck(Truck truck) { this.truck = truck; }
    public Cargo getCargo() { return cargo; }
    public void setCargo(Cargo cargo) { this.cargo = cargo; }
    public Route getRoute() { return route; }
    public void setRoute(Route route) { this.route = route; }
    public LocalDate getDepartureDate() { return departureDate; }
    public void setDepartureDate(LocalDate departureDate) { this.departureDate = departureDate; }
    public LocalDate getDepartureDateActual() { return departureDateActual; }
    public void setDepartureDateActual(LocalDate departureDateActual) { this.departureDateActual = departureDateActual; }
    public LocalDate getArrivalDate() { return arrivalDate; }
    public void setArrivalDate(LocalDate arrivalDate) { this.arrivalDate = arrivalDate; }
    public LocalDate getArrivalDateActual() { return arrivalDateActual; }
    public void setArrivalDateActual(LocalDate arrivalDateActual) { this.arrivalDateActual = arrivalDateActual; }
    public TripStatus getTripStatus() { return tripStatus; }
    public void setTripStatus(TripStatus tripStatus) { this.tripStatus = tripStatus; }
    
    // ДОБАВЛЕНО: метод для получения CSS-класса статуса
    @Transient
    public String getStatusClass() {
        switch (tripStatus) {
            case Запланирован:
                return "status-planned";
            case Выполняется:
                return "status-ongoing";
            case Завершен:
                return "status-completed";
            default:
                return "";
        }
    }
}