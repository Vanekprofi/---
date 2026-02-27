package com.shulepov.truckdrivers.repository;

import com.shulepov.truckdrivers.entity.Driver;
import com.shulepov.truckdrivers.enums.DriverStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * <summary>
 * Репозиторий для работы с сущностью водителя.
 * </summary>
 * <remarks>
 * <para>Предоставляет методы для выполнения CRUD операций с водителями.</para>
 * <para>Наследуется от JpaRepository для автоматической реализации стандартных методов.</para>
 * <para>Соответствует таблице 'drivers' в схеме 'truck_drivers'.</para>
 * </remarks>
 */
@Repository
public interface DriverRepository extends JpaRepository<Driver, Long> {
    
    /**
     * <summary>
     * Находит водителя по номеру водительского удостоверения.
     * </summary>
     * <param name="licenseNumber">Номер лицензии</param>
     * <returns>Водитель или пустой результат</returns>
     */
    Optional<Driver> findByLicenseNumber(String licenseNumber);
    
    /**
     * <summary>
     * Находит водителя по номеру телефона.
     * </summary>
     * <param name="phoneNumber">Номер телефона</param>
     * <returns>Водитель или пустой результат</returns>
     */
    Optional<Driver> findByPhoneNumber(String phoneNumber);
    
    /**
     * <summary>
     * Проверяет существование водителя по номеру лицензии.
     * </summary>
     * <param name="licenseNumber">Номер лицензии</param>
     * <returns>true, если существует; иначе false</returns>
     */
    boolean existsByLicenseNumber(String licenseNumber);
    
    /**
     * <summary>
     * Проверяет существование водителя по номеру телефона.
     * </summary>
     * <param name="phoneNumber">Номер телефона</param>
     * <returns>true, если существует; иначе false</returns>
     */
    boolean existsByPhoneNumber(String phoneNumber);
    
    /**
     * <summary>
     * Находит всех водителей с указанным статусом.
     * </summary>
     * <param name="status">Статус водителя</param>
     * <returns>Список водителей</returns>
     */
    List<Driver> findByDriverStatus(DriverStatus status);
    
    /**
     * <summary>
     * Находит водителей по части фамилии (регистронезависимый поиск).
     * </summary>
     * <param name="surname">Часть фамилии для поиска</param>
     * <returns>Список найденных водителей</returns>
     */
    @Query("SELECT d FROM Driver d WHERE LOWER(d.surname) LIKE LOWER(CONCAT('%', :surname, '%'))")
    List<Driver> findBySurnameContaining(@Param("surname") String surname);
}