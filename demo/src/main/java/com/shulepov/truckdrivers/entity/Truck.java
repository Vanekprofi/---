package com.shulepov.truckdrivers.entity;

import com.shulepov.truckdrivers.enums.TruckStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "trucks", schema = "truck_drivers")
public class Truck {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    
    @NotBlank(message = "Марка не может быть пустой")
    @Size(max = 50, message = "Марка не должна превышать 50 символов")
    @Column(name = "brand", nullable = false, length = 50)
    private String brand;
    
    @NotBlank(message = "Модель не может быть пустой")
    @Size(max = 50, message = "Модель не должна превышать 50 символов")
    @Column(name = "model", nullable = false, length = 50)
    private String model;
    
    @Min(value = 1900, message = "Год выпуска должен быть не менее 1900")
    @Max(value = 2100, message = "Год выпуска должен быть не более 2100")
    @Column(name = "year")
    private Integer year;
    
    @NotNull(message = "Грузоподъемность обязательна")
    @Min(value = 0, message = "Грузоподъемность не может быть отрицательной")
    @Column(name = "capacity_tons", nullable = false, precision = 10, scale = 2)
    private BigDecimal capacityTons;
    
    @NotBlank(message = "Номерной знак не может быть пустым")
    @Size(max = 20, message = "Номерной знак не должен превышать 20 символов")
    @Column(name = "plate_number", nullable = false, length = 20, unique = true)
    private String plateNumber;
    
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR) // ИСПРАВЛЕНО: явное указание типа для перечисления
    @Column(name = "truck_status", nullable = false)
    private TruckStatus truckStatus;
    
    @OneToMany(mappedBy = "truck", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Trip> trips = new ArrayList<>();
    
    public Truck() {}
    
    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }
    public BigDecimal getCapacityTons() { return capacityTons; }
    public void setCapacityTons(BigDecimal capacityTons) { this.capacityTons = capacityTons; }
    public String getPlateNumber() { return plateNumber; }
    public void setPlateNumber(String plateNumber) { this.plateNumber = plateNumber; }
    public TruckStatus getTruckStatus() { return truckStatus; }
    public void setTruckStatus(TruckStatus truckStatus) { this.truckStatus = truckStatus; }
    public List<Trip> getTrips() { return trips; }
    public void setTrips(List<Trip> trips) { this.trips = trips; }
    
    @Transient
    public String getStatusClass() {
        switch (truckStatus) {
            case Свободен: return "status-free";
            case В_рейсе: return "status-busy";
            case На_ремонте: return "status-repair";
            default: return "";
        }
    }
}