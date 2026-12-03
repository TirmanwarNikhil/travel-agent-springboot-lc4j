package com.nikhil.travel.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class RequestReponseDto {

	public record TravelPlanRequest(@NotBlank String destination, @Positive int budget, @Positive int days) {
	}

	public record TravelPlanResponse(String travelPlan) {
	}

}
