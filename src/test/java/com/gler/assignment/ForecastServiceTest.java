package com.gler.assignment;

import com.gler.assignment.dto.ForecastRequest;
import com.gler.assignment.model.Forecast;
import com.gler.assignment.repository.ForecastRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ForecastServiceTest {

	@Mock
	private ForecastRepository repository;

	@InjectMocks
	private com.gler.assignment.service.ForecastService forecastService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testProcessAndSaveForecast() {
		// Prepare mock request
		ForecastRequest request = new ForecastRequest();
		request.setAddTemprature(true);
		request.setAddHumidity(true);
		request.setAddWindSpeed(true);

		// Prepare mock entity to return
		Forecast mockForecast = new Forecast();
		mockForecast.setDate(LocalDate.now());
		mockForecast.setMaxTemperature(25.5);

		when(repository.save(any(Forecast.class))).thenReturn(mockForecast);

		// Execute service method
		Forecast result = forecastService.processAndSaveForecast(request);

		// Verify results
		assertNotNull(result);
		assertEquals(25.5, result.getMaxTemperature());
		verify(repository, times(1)).save(any(Forecast.class));
	}
}
