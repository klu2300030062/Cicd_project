package com.hemocell.repository;

import com.hemocell.entity.HostBloodDrive;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HostBloodDriveRepository extends JpaRepository<HostBloodDrive, Long> {

    // Find all drives by city
    List<HostBloodDrive> findByCity(String city);

    // Find drives by institute name (case insensitive)
    List<HostBloodDrive> findByInstituteContainingIgnoreCase(String institute);

    // Find drives by name (case insensitive)
    List<HostBloodDrive> findByNameContainingIgnoreCase(String name);

    // Find drives by email
    List<HostBloodDrive> findByEmail(String email);
}
