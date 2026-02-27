package com.shulepov.truckdrivers.repository;

import com.shulepov.truckdrivers.entity.Route;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * <summary>
 * Репозиторий для работы с маршрутами.
 */
@Repository
public interface RouteRepository extends JpaRepository<Route, Long> {
}