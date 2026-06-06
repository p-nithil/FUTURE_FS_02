package com.leadtrack.repository;

import com.leadtrack.model.Lead;
import com.leadtrack.model.LeadStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LeadRepository extends JpaRepository<Lead, Long> {

    // Find all leads with a specific status
    List<Lead> findByStatus(LeadStatus status);

    // Search by name containing a keyword (case-insensitive)
    List<Lead> findByNameContainingIgnoreCase(String name);

    // Search by email containing a keyword
    List<Lead> findByEmailContainingIgnoreCase(String email);

    // Count leads by status (used for dashboard stats)
    long countByStatus(LeadStatus status);
}
