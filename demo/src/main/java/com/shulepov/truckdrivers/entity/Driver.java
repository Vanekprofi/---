package com.shulepov.truckdrivers.entity;

import com.shulepov.truckdrivers.enums.DriverStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "drivers", schema = "truck_drivers")
public class Driver {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;
    
    @NotBlank(message = "Фамилия не может быть пустой")
    @Size(max = 50, message = "Фамилия не должна превышать 50 символов")
    @Column(name = "surname", nullable = false, length = 50)
    private String surname;
    
    @NotBlank(message = "Имя не может быть пустым")
    @Size(max = 50, message = "Имя не должно превышать 50 символов")
    @Column(name = "name", nullable = false, length = 50)
    private String name;
    
    @Size(max = 50, message = "Отчество не должно превышать 50 символов")
    @Column(name = "middle_name", length = 50)
    private String middleName;
    
    @Column(name = "birth_date")
    private LocalDate birthDate;
    
    @NotBlank(message = "Номер телефона не может быть пустым")
    @Pattern(regexp = "^\\d{11}$", message = "Номер телефона должен содержать 11 цифр")
    @Column(name = "phone_number", nullable = false, length = 11)
    private String phoneNumber;
    
    @NotBlank(message = "Номер лицензии не может быть пустым")
    @Size(max = 30, message = "Номер лицензии не должен превышать 30 символов")
    @Column(name = "license_number", nullable = false, length = 30, unique = true)
    private String licenseNumber;
    
    @Enumerated(EnumType.STRING)
    @JdbcTypeCode(SqlTypes.VARCHAR) // ИСПРАВЛЕНО: явное указание типа для перечисления
    @Column(name = "driver_status", nullable = false)
    private DriverStatus driverStatus;
    
    @OneToMany(mappedBy = "driver", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Trip> trips = new ArrayList<>();
    
    public Driver() {}
    
    // Геттеры и сеттеры
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getMiddleName() { return middleName; }
    public void setMiddleName(String middleName) { this.middleName = middleName; }
    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public String getLicenseNumber() { return licenseNumber; }
    public void setLicenseNumber(String licenseNumber) { this.licenseNumber = licenseNumber; }
    public DriverStatus getDriverStatus() { return driverStatus; }
    public void setDriverStatus(DriverStatus driverStatus) { this.driverStatus = driverStatus; }
    public List<Trip> getTrips() { return trips; }
    public void setTrips(List<Trip> trips) { this.trips = trips; }
    
    @Transient
    public String getFullName() {
        if (middleName != null && !middleName.trim().isEmpty()) {
            return surname + " " + name.charAt(0) + "." + middleName.charAt(0) + ".";
        }
        return surname + " " + name.charAt(0) + ".";
    }
    
    @Transient
    public String getStatusClass() {
        switch (driverStatus) {
            case Свободен: return "status-free";
            case В_отпуске: return "status-vacation";
            case В_рейсе: return "status-busy";
            case На_больничном: return "status-sick";
            default: return "";
        }
    }
}