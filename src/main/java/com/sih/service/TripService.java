package com.sih.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sih.ai.AIService;
import com.sih.dto.ItineraryResponse;
import com.sih.entity.PermitRule;
import com.sih.entity.Provider;
import com.sih.entity.Trip;
import com.sih.repository.TripRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TripService {

    private final TripRepository repository;
    private final AIService aiService;
    private final PermitRuleService permitRuleService;
    private final ObjectMapper objectMapper;
    private final ProviderService providerService;

    public TripService(
            TripRepository repository,
            AIService aiService,
            PermitRuleService permitRuleService,
            ProviderService providerService,
            ObjectMapper objectMapper) {

        this.repository = repository;
        this.aiService = aiService;
        this.permitRuleService = permitRuleService;
        this.objectMapper = objectMapper;
        this.providerService = providerService;
    }

    public Trip createTrip(Trip trip) {

        // Get verified providers from database
        List<Provider> providers =
                providerService.getProvidersByDestination(
                        trip.getDestination()
                );

        // Get verified permit rules from database
        List<PermitRule> permitRules =
                permitRuleService.getPermitRulesByDestinationAndNationality(
                        trip.getDestination(),
                        trip.getNationality()
                );

        // Convert permit rules into text for AI
        String permitInformation = permitRules.stream()
                .map(rule -> String.format(
                        "Place: %s, Permit Required: %s, Fee: %.2f, Documents: %s, Validity: %s, Rules: %s",
                        rule.getPlaceName(),
                        rule.isPermitRequired(),
                        rule.getFee(),
                        rule.getRequiredDocuments(),
                        rule.getValidity(),
                        rule.getRules()
                ))
                .toList()
                .toString();

        // Convert providers into text for AI
        String providerInformation = providers.stream()
                .map(provider -> String.format(
                        "Name: %s, Type: %s, Destination: %s, Rating: %.1f, Price: %.2f, Description: %s",
                        provider.getName(),
                        provider.getType(),
                        provider.getDestination(),
                        provider.getRating(),
                        provider.getPrice(),
                        provider.getDescription()
                ))
                .toList()
                .toString();

        // Create AI prompt
        String prompt = """
                Create a personalized travel itinerary.

                Destination: %s
                Duration: %d days
                Maximum Budget: %.2f
                Interests: %s
                Number of Travellers: %d
                Nationality: %s
                Transport: %s
                Accommodation: %s

                Create a realistic day-by-day travel itinerary based on
                the destination, duration, budget, interests, number of
                travellers, nationality, transport and accommodation.

                The total estimated cost must stay within the maximum budget.

                For each day include:
                - Places to visit
                - Activities
                - Suggested timing
                - Food or local experience suggestions
                - Approximate cost

                IMPORTANT:
                - Return ONLY valid JSON.
                - Do not return Markdown.
                - Do not use ```json.
                - Do not use ``` at all.
                - Do not write any explanation before or after the JSON.
                - The JSON must be directly parseable by a standard JSON parser.
                - Create exactly one day object for each requested day.
                - estimatedCost and totalEstimatedCost must be numbers.
                - Keep totalEstimatedCost within the maximum budget.
                - Use approximate costs only.
                - Do not invent verified information.

                VERIFIED PERMIT INFORMATION FROM DATABASE:

                %s

                Use this permit information when planning the itinerary.
                Do not invent permit requirements, fees, documents, validity,
                or rules that are not present in the verified permit information.

                The traveller nationality is:

                %s

                Consider nationality when discussing documents and permits.
                Do not assume Indian and foreign travellers have the same
                requirements.

                VERIFIED PROVIDER INFORMATION FROM DATABASE:

                %s

                Use these providers when appropriate.
                Only recommend providers present in the verified provider
                information.

                Do not invent provider names, ratings, prices, contact details,
                or other provider information.

                Return exactly this JSON structure:

                {
                  "destination": "destination name",
                  "duration": 3,
                  "days": [
                    {
                      "day": 1,
                      "title": "Day title",
                      "activities": [
                        "Activity 1",
                        "Activity 2"
                      ],
                      "estimatedCost": 2000
                    }
                  ],
                  "totalEstimatedCost": 8000,
                  "tips": [
                    "Tip 1",
                    "Tip 2"
                  ]
                }
                """.formatted(
                trip.getDestination(),
                trip.getDuration(),
                trip.getBudget(),
                trip.getInterests(),
                trip.getTravellers(),
                trip.getNationality(),
                trip.getTransport(),
                trip.getAccommodation(),
                permitInformation,
                trip.getNationality(),
                providerInformation
        );

        // Ask Groq
        String itineraryJson = aiService.askGemini(prompt);

        try {

            // Convert AI JSON into Java object
            ItineraryResponse itineraryResponse =
                    objectMapper.readValue(
                            itineraryJson,
                            ItineraryResponse.class
                    );

            // Get AI estimated cost
            double aiEstimatedCost =
                    itineraryResponse.getTotalEstimatedCost();

            // Safety check: AI must not exceed user's budget
            if (aiEstimatedCost > trip.getBudget()) {
                throw new RuntimeException(
                        "AI generated itinerary exceeds the maximum budget."
                );
            }

            // Save calculated cost
            trip.setEstimatedCost(aiEstimatedCost);

            // Save structured itinerary JSON
            trip.setItinerary(
                    objectMapper.writeValueAsString(
                            itineraryResponse
                    )
            );

        } catch (JsonProcessingException e) {

            throw new RuntimeException(
                    "AI returned invalid itinerary JSON",
                    e
            );
        }

        // Save trip
        return repository.save(trip);
    }

    public List<Trip> getAllTrips() {
        return repository.findAll();
    }

    public Trip getTripById(Long id) {
        return repository.findById(id).orElse(null);
    }
}