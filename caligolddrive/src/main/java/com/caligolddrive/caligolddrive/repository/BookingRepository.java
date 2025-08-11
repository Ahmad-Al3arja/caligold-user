package com.caligolddrive.caligolddrive.repository;

import com.caligolddrive.caligolddrive.entity.Booking;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    
    Page<Booking> findByStatus(Booking.BookingStatus status, Pageable pageable);
    
    @Query("SELECT COUNT(b) FROM Booking b WHERE b.status = :status")
    long countByStatus(Booking.BookingStatus status);
    
    List<Booking> findTop10ByOrderByCreatedAtDesc();
    
    @Query("SELECT b FROM Booking b WHERE b.pickupDateTime BETWEEN :start AND :end")
    Page<Booking> findByPickupDateTimeBetween(LocalDateTime start, LocalDateTime end, Pageable pageable);
    
    Optional<Booking> findByBookingReference(String bookingReference);
} 