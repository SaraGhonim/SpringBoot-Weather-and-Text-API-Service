package com.gler.assignment.controller;

import com.gler.assignment.dto.ForecastRequest;
import com.gler.assignment.model.Forecast;
import com.gler.assignment.service.ForecastService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class ForecastController {

	@Autowired
	private ForecastService forecastService;

	@PostMapping("/forcast")
	public ResponseEntity<Forecast> getForecast(@Valid @RequestBody ForecastRequest request) {

		Forecast savedForecast = forecastService.processAndSaveForecast(request);
		return ResponseEntity.ok(savedForecast);
	}
}
