package com.caligolddrive.caligolddrive.repository;

import com.caligolddrive.caligolddrive.entity.Vehicle;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    
    Page<Vehicle> findByIsAvailableTrue(Pageable pageable);
    
    Page<Vehicle> findByType(Vehicle.VehicleType type, Pageable pageable);
    
    Page<Vehicle> findByTypeAndIsAvailableTrue(Vehicle.VehicleType type, Pageable pageable);
    
    List<Vehicle> findByIsFeaturedTrueAndIsAvailableTrue();
    
    @Query("SELECT v FROM Vehicle v WHERE v.isAvailable = true AND v.passengerCapacity >= :minCapacity")
    Page<Vehicle> findAvailableVehiclesWithMinCapacity(int minCapacity, Pageable pageable);
    
    @Query("SELECT COUNT(v) FROM Vehicle v WHERE v.isAvailable = true")
    long countByIsAvailableTrue();
} 