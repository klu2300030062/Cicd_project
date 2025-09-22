package com.hemocell.repository;

import com.hemocell.entity.DonateBlood;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DonateBloodRepository extends JpaRepository<DonateBlood, Long> {

    // Find all donations by blood type
    List<DonateBlood> findByBloodType(String bloodType);

    // Find donations by name (case insensitive)
    List<DonateBlood> findByNameContainingIgnoreCase(String name);

    // Find donations by email
    List<DonateBlood> findByEmail(String email);
}
