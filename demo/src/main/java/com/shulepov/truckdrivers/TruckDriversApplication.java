package com.shulepov.truckdrivers;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * <summary>
 * Главный класс приложения системы управления водителями и грузовиками.
 * </summary>
 * <remarks>
 * <para>Точка входа в Spring Boot приложение.</para>
 * <para>Приложение реализует полный функционал CRUD для управления:</para>
 * <list type="bullet">
 *   <item>Водителями (drivers)</item>
 *   <item>Грузовиками (trucks)</item>
 *   <item>Грузами (cargos)</item>
 *   <item>Маршрутами (routes)</item>
 *   <item>Рейсами (trips)</item>
 * </list>
 * </remarks>
 * <example>
 * Запуск приложения:
 * <code>
 * mvn spring-boot:run
 * </code>
 * Доступ к веб-интерфейсу: http://localhost:8080/
 */
@SpringBootApplication
public class TruckDriversApplication {

    /**
     * <summary>
     * Главный метод запуска приложения.
     * </summary>
     * <param name="args">Аргументы командной строки</param>
     */
    public static void main(String[] args) {
        SpringApplication.run(TruckDriversApplication.class, args);
    }
}       