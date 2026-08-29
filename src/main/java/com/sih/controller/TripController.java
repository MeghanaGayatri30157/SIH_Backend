package com.sih.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sih.dto.ItineraryResponse;
import com.sih.dto.TripResponse;
import com.sih.entity.Trip;
import com.sih.service.PermitRuleService;
import com.sih.service.ProviderService;
import com.sih.service.TripService;

import jakarta.validation.Valid;

import com.sih.entity.Provider;
import org.springframework.web.bind.annotation.*;
import com.sih.entity.PermitRule;
import java.util.List;

@RestController
@RequestMapping("/trips")
public class TripController {

	private final TripService service;
	private final ObjectMapper objectMapper;
	private final PermitRuleService permitRuleService;
	private final ProviderService providerService;

	public TripController(
	        TripService service,
	        ObjectMapper objectMapper,
	        PermitRuleService permitRuleService,
	        ProviderService providerService) {

	    this.service = service;
	    this.objectMapper = objectMapper;
	    this.permitRuleService = permitRuleService;
	    this.providerService=providerService;
	}

    @PostMapping("/plan")
    public TripResponse createTrip(@Valid @RequestBody Trip trip)
            throws JsonProcessingException {

        Trip savedTrip = service.createTrip(trip);

        return convertToResponse(savedTrip);
    }

    @GetMapping
    public List<TripResponse> getAllTrips()
            throws JsonProcessingException {

        return service.getAllTrips()
                .stream()
                .map(trip -> {
                    try {
                        return convertToResponse(trip);
                    } catch (JsonProcessingException e) {
                        throw new RuntimeException(
                                "Invalid itinerary JSON for trip: " + trip.getId(),
                                e
                        );
                    }
                })
                .toList();
    }

    @GetMapping("/{id}")
    public TripResponse getTrip(@PathVariable Long id)
            throws JsonProcessingException {

        Trip trip = service.getTripById(id);

        if (trip == null) {
            return null;
        }

        return convertToResponse(trip);
    }

    private TripResponse convertToResponse(Trip trip)
            throws JsonProcessingException {

        TripResponse response = new TripResponse();

        response.setId(trip.getId());
        response.setDestination(trip.getDestination());
        response.setDuration(trip.getDuration());
        response.setBudget(trip.getBudget());
        response.setInterests(trip.getInterests());
        response.setTravellers(trip.getTravellers());
        response.setTransport(trip.getTransport());
        response.setAccommodation(trip.getAccommodation());
        response.setEstimatedCost(trip.getEstimatedCost());

        ItineraryResponse itinerary =
                objectMapper.readValue(
                        trip.getItinerary(),
                        ItineraryResponse.class
                );

        response.setItinerary(itinerary);

        List<PermitRule> permitRules =
                permitRuleService.getPermitRulesByDestination(
                        trip.getDestination()
                );

        response.setPermitRules(permitRules);
        List<Provider> providers =
                providerService.getProvidersByDestination(
                        trip.getDestination()
                );

        response.setProviders(providers);

        return response;
        
    }
}