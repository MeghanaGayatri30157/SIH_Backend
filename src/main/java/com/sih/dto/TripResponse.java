package com.sih.dto;

import com.sih.entity.PermitRule;
import com.sih.entity.Provider;
import java.util.List;
public class TripResponse {

    private Long id;
    private String destination;
    private int duration;
    private double budget;
    private String interests;
    private int travellers;
    private String transport;
    private String accommodation;
    private double estimatedCost;
    private ItineraryResponse itinerary;
    private List<PermitRule> permitRules;
    private List<Provider> providers;

    public TripResponse() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public String getInterests() {
        return interests;
    }

    public void setInterests(String interests) {
        this.interests = interests;
    }

    public int getTravellers() {
        return travellers;
    }

    public void setTravellers(int travellers) {
        this.travellers = travellers;
    }

    public String getTransport() {
        return transport;
    }

    public void setTransport(String transport) {
        this.transport = transport;
    }

    public String getAccommodation() {
        return accommodation;
    }

    public void setAccommodation(String accommodation) {
        this.accommodation = accommodation;
    }

    public double getEstimatedCost() {
        return estimatedCost;
    }

    public void setEstimatedCost(double estimatedCost) {
        this.estimatedCost = estimatedCost;
    }

    public ItineraryResponse getItinerary() {
        return itinerary;
    }

    public void setItinerary(ItineraryResponse itinerary) {
        this.itinerary = itinerary;
    }
    public List<PermitRule> getPermitRules() {
        return permitRules;
    }

    public void setPermitRules(List<PermitRule> permitRules) {
        this.permitRules = permitRules;
    }
    public List<Provider> getProviders() {
        return providers;
    }

    public void setProviders(List<Provider> providers) {
        this.providers = providers;
    }
}