package com.sih.repository;

import com.sih.entity.EmergencyContact;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmergencyContactRepository
        extends JpaRepository<EmergencyContact, Long> {
}