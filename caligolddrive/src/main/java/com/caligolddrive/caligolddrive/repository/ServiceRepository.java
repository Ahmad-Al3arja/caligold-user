// Enhanced ServiceRepository.java
package com.caligolddrive.caligolddrive.repository;

import com.caligolddrive.caligolddrive.entity.Service;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ServiceRepository extends JpaRepository<Service, Long> {
    List<Service> findByIsActiveTrueOrderByDisplayOrderAsc();
    List<Service> findByIsFeaturedTrueAndIsActiveTrueOrderByDisplayOrderAsc();
}