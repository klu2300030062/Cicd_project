package com.hemocell.repository;

import com.hemocell.entity.UserTracking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface UserTrackingRepository extends JpaRepository<UserTracking, Long> {

    // Find all tracking records by source
    List<UserTracking> findBySource(String source);

    // Find tracking records by date
    List<UserTracking> findByDate(LocalDate date);

    // Find tracking records by email
    List<UserTracking> findByEmail(String email);

    // Find tracking records by name (case insensitive)
    List<UserTracking> findByNameContainingIgnoreCase(String name);

    // Find tracking records by date range
    List<UserTracking> findByDateBetween(LocalDate startDate, LocalDate endDate);
}
