package com.sih.repository;

import com.sih.entity.PermitRule;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PermitRuleRepository extends JpaRepository<PermitRule, Long> {

    List<PermitRule> findByDestination(String destination);

    List<PermitRule> findByDestinationAndNationality(
            String destination,
            String nationality
    );
}