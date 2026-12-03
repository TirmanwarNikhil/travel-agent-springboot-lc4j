package com.nikhil.travel.controller;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.nikhil.travel.ai.service.TravelAdvisor;
import com.nikhil.travel.dto.RequestReponseDto.TravelPlanRequest;
import com.nikhil.travel.dto.RequestReponseDto.TravelPlanResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/travel-plans")
public class TravelPlanController {

	private final ObjectProvider<TravelAdvisor> travelAdvisorProvider;

	public TravelPlanController(ObjectProvider<TravelAdvisor> travelAdvisorProvider) {
		this.travelAdvisorProvider = travelAdvisorProvider;
	}

	@PostMapping
	public TravelPlanResponse createTravelPlan(@Valid @RequestBody TravelPlanRequest request) {
		TravelAdvisor travelAdvisor = travelAdvisorProvider.getIfAvailable();
		if (travelAdvisor == null) {
			throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
					"Set the OPENAI_API_KEY environment variable to generate travel plans.");
		}

		String travelPlan = travelAdvisor.planTrip(request.destination(), request.budget(), request.days());
		return new TravelPlanResponse(travelPlan);
	}

}
