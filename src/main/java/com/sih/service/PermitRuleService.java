package com.sih.service;

import com.sih.entity.PermitRule;
import com.sih.repository.PermitRuleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PermitRuleService {

    private final PermitRuleRepository repository;

    public PermitRuleService(PermitRuleRepository repository) {
        this.repository = repository;
    }

    public PermitRule createPermitRule(PermitRule permitRule) {
        return repository.save(permitRule);
    }

    public List<PermitRule> getAllPermitRules() {
        return repository.findAll();
    }

    public List<PermitRule> getPermitRulesByDestination(String destination) {
        return repository.findByDestination(destination);
    }

    public List<PermitRule> getPermitRulesByDestinationAndNationality(
            String destination,
            String nationality) {

        return repository.findByDestinationAndNationality(
                destination,
                nationality
        );
    }

    public PermitRule getPermitRuleById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deletePermitRule(Long id) {
        repository.deleteById(id);
    }
}