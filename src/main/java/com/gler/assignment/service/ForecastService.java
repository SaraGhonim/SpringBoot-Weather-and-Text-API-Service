package com.gler.assignment.service;

import com.gler.assignment.dto.ForecastRequest;
import com.gler.assignment.model.Forecast;
import com.gler.assignment.repository.ForecastRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@Service
public class ForecastService {

	@Autowired
	private ForecastRepository repository;

	private final String API_URL = "https://api.open-meteo.com/v1/forecast?latitude=52.52&longitude=13.41&hourly=temperature_2m,relative_humidity_2m,wind_speed_10m";

	public Forecast processAndSaveForecast(ForecastRequest request) {
		RestTemplate restTemplate = new RestTemplate();

		// 1. Call External API
		Map<String, Object> response = restTemplate.getForObject(API_URL, Map.class);
		Map<String, Object> hourly = (Map<String, Object>) response.get("hourly");

		Forecast forecast = new Forecast();
		forecast.setDate(LocalDate.now());

		// 2.Data Processing
		if (request.getAddTemprature()) {
			List<Double> temps = (List<Double>) hourly.get("temperature_2m");
			forecast.setMaxTemperature(Collections.max(temps));
		}
		if (request.getAddHumidity()) {
			List<Integer> hums = (List<Integer>) hourly.get("relative_humidity_2m");
			forecast.setMaxHumidity(Double.valueOf(Collections.max(hums)));
		}
		if (request.getAddWindSpeed()) {
			List<Double> winds = (List<Double>) hourly.get("wind_speed_10m");
			forecast.setMaxWindSpeed(Collections.max(winds));
		}

		// 3.Save to H2 Database
		return repository.save(forecast);
	}
}
