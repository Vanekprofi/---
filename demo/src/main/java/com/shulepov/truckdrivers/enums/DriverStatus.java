package com.shulepov.truckdrivers.enums;

/**
 * <summary>
 * Перечисление статусов водителя.
 * </summary>
 * <remarks>
 * Определяет возможные состояния водителя в системе управления.
 * Соответствует типу данных driver_statuses в базе данных PostgreSQL.
 * </remarks>
 * <example>
 * <code>
 * Driver driver = new Driver();
 * driver.setDriverStatus(DriverStatus.Свободен);
 * </code>
 * </example>
 * <author>Иван Шулепов, группа Ит-2</author>
 */
public enum DriverStatus {
    
    /**
     * <summary>
     * Водитель свободен и доступен для назначения на рейс.
     * </summary>
     */
    Свободен,
    
    /**
     * <summary>
     * Водитель находится в отпуске и недоступен для работы.
     * </summary>
     */
    В_отпуске,
    
    /**
     * <summary>
     * Водитель находится в рейсе и временно недоступен.
     * </summary>
     */
    В_рейсе,
    
    /**
     * <summary>
     * Водитель находится на больничном и временно недоступен.
     * </summary>
     */
    На_больничном
}