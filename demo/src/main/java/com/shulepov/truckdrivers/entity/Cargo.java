package com.shulepov.truckdrivers.entity;

import com.shulepov.truckdrivers.enums.CargoStatus;
import com.shulepov.truckdrivers.enums.CargoType;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cargos", schema = "truck_drivers")
public class Cargo {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    
    @NotBlank(message = "Описание груза обязательно")
    @Size(max = 100, message = "Описание не должно превышать 100 символов")
    @Column(name = "description", nullable = false, length = 100)
    private String description;
    
    @NotNull(message = "Вес груза обязателен")
    @Min(value = 0, message = "Вес не может быть отрицательным")
    @Column(name = "weight_tons", nullable = false, precision = 10, scale = 2)
    private BigDecimal weightTons;
    
    @NotBlank(message = "Отправитель обязателен")
    @Size(max = 100, message = "Отправитель не должен превышать 100 символов")
    @Column(name = "sender", nullable = false, length = 100)
    private String sender;
    
    @NotBlank(message = "Получатель обязателен")
    @Size(max = 100, message = "Получатель не должен превышать 100 символов")
    @Column(name = "receiver", nullable = false, length = 100)
    private String receiver;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "cargo_type", nullable = false)
    private CargoType cargoType;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "cargo_status", nullable = false)
    private CargoStatus cargoStatus;
    
    @OneToMany(mappedBy = "cargo", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Trip> trips = new ArrayList<>();
    
    public Cargo() {}
    
    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public BigDecimal getWeightTons() { return weightTons; }
    public void setWeightTons(BigDecimal weightTons) { this.weightTons = weightTons; }
    public String getSender() { return sender; }
    public void setSender(String sender) { this.sender = sender; }
    public String getReceiver() { return receiver; }
    public void setReceiver(String receiver) { this.receiver = receiver; }
    public CargoType getCargoType() { return cargoType; }
    public void setCargoType(CargoType cargoType) { this.cargoType = cargoType; }
    public CargoStatus getCargoStatus() { return cargoStatus; }
    public void setCargoStatus(CargoStatus cargoStatus) { this.cargoStatus = cargoStatus; }
    public List<Trip> getTrips() { return trips; }
    public void setTrips(List<Trip> trips) { this.trips = trips; }
    
    // ДОБАВЛЕНО: метод для получения CSS-класса статуса
    @Transient
    public String getStatusClass() {
        switch (cargoStatus) {
            case Доставлен:
                return "status-delivered";
            case Не_доставлен:
                return "status-undelivered";
            case В_пути:
                return "status-in-transit";
            default:
                return "";
        }
    }
}