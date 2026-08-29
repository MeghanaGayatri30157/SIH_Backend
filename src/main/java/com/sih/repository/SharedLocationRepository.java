package com.sih.repository;

import com.sih.entity.SharedLocation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SharedLocationRepository
        extends JpaRepository<SharedLocation, Long> {
}