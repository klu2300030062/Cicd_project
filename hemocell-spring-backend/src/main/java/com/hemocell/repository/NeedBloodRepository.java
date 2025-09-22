package com.hemocell.repository;

import com.hemocell.entity.NeedBlood;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NeedBloodRepository extends JpaRepository<NeedBlood, Long> {

    // Find all requests by blood type
    List<NeedBlood> findByBloodType(String bloodType);

    // Find requests by name (case insensitive)
    List<NeedBlood> findByNameContainingIgnoreCase(String name);

    // Find requests by email
    List<NeedBlood> findByEmail(String email);
}
