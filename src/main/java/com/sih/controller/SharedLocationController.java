package com.sih.controller;

import com.sih.entity.SharedLocation;
import com.sih.service.SharedLocationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/locations")
public class SharedLocationController {

    private final SharedLocationService service;

    public SharedLocationController(SharedLocationService service) {
        this.service = service;
    }

    @PostMapping("/share")
    public SharedLocation shareLocation(
            @RequestBody SharedLocation location) {

        return service.saveLocation(location);
    }

    @GetMapping
    public List<SharedLocation> getAllLocations() {
        return service.getAllLocations();
    }

    @GetMapping("/{id}")
    public SharedLocation getLocation(
            @PathVariable Long id) {

        return service.getLocationById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteLocation(@PathVariable Long id) {

        service.deleteLocation(id);

        return "Location deleted successfully";
    }
}