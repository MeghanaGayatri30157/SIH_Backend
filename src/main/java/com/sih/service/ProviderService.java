package com.sih.service;

import com.sih.entity.Provider;
import com.sih.repository.ProviderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProviderService {

    private final ProviderRepository repository;

    public ProviderService(ProviderRepository repository) {
        this.repository = repository;
    }

    public Provider createProvider(Provider provider) {
        return repository.save(provider);
    }

    public List<Provider> getAllProviders() {
        return repository.findAll();
    }

    public Provider getProviderById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public List<Provider> getProvidersByDestination(String destination) {
        return repository.findByDestinationIgnoreCase(destination);
    }

    public List<Provider> getProvidersByType(String type) {
        return repository.findByTypeIgnoreCase(type);
    }

    public List<Provider> getProvidersByDestinationAndType(
            String destination,
            String type) {

        return repository.findByDestinationIgnoreCaseAndTypeIgnoreCase(
                destination,
                type
        );
    }

    public void deleteProvider(Long id) {
        repository.deleteById(id);
    }
}