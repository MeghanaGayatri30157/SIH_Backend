package com.sih.repository;

import com.sih.entity.Provider;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProviderRepository extends JpaRepository<Provider, Long> {

    List<Provider> findByDestinationIgnoreCase(String destination);

    List<Provider> findByTypeIgnoreCase(String type);

    List<Provider> findByDestinationIgnoreCaseAndTypeIgnoreCase(
            String destination,
            String type
    );
}