package com.sih.controller;

import com.sih.entity.Provider;
import com.sih.service.ProviderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/providers")
public class ProviderController {

    private final ProviderService service;

    public ProviderController(ProviderService service) {
        this.service = service;
    }

    @PostMapping
    public Provider createProvider(@RequestBody Provider provider) {
        return service.createProvider(provider);
    }

    @GetMapping
    public List<Provider> getAllProviders() {
        return service.getAllProviders();
    }

    @GetMapping("/{id}")
    public Provider getProviderById(@PathVariable Long id) {
        return service.getProviderById(id);
    }

    @GetMapping("/destination/{destination}")
    public List<Provider> getByDestination(
            @PathVariable String destination) {

        return service.getProvidersByDestination(destination);
    }

    @GetMapping("/type/{type}")
    public List<Provider> getByType(
            @PathVariable String type) {

        return service.getProvidersByType(type);
    }

    @GetMapping("/search")
    public List<Provider> getByDestinationAndType(
            @RequestParam String destination,
            @RequestParam String type) {

        return service.getProvidersByDestinationAndType(
                destination,
                type
        );
    }

    @DeleteMapping("/{id}")
    public String deleteProvider(@PathVariable Long id) {

        service.deleteProvider(id);

        return "Provider deleted successfully";
    }
}