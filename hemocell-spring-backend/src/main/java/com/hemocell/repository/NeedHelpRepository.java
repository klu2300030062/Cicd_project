package com.hemocell.repository;

import com.hemocell.entity.NeedHelp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NeedHelpRepository extends JpaRepository<NeedHelp, Long> {

    // Find help requests by reason (case insensitive)
    List<NeedHelp> findByReasonContainingIgnoreCase(String reason);

    // Find help requests by name (case insensitive)
    List<NeedHelp> findByNameContainingIgnoreCase(String name);

    // Find help requests by email
    List<NeedHelp> findByEmail(String email);
}
