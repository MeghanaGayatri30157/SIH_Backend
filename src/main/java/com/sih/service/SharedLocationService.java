package com.sih.service;

import com.sih.entity.SharedLocation;
import com.sih.repository.SharedLocationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SharedLocationService {

    private final SharedLocationRepository repository;

    public SharedLocationService(SharedLocationRepository repository) {
        this.repository = repository;
    }

    public SharedLocation saveLocation(SharedLocation location) {

        location.setSharedAt(LocalDateTime.now());

        return repository.save(location);
    }

    public List<SharedLocation> getAllLocations() {
        return repository.findAll();
    }

    public SharedLocation getLocationById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteLocation(Long id) {
        repository.deleteById(id);
    }
}