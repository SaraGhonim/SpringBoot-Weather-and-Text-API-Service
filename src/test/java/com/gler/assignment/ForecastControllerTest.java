package com.gler.assignment;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gler.assignment.controller.ForecastController;
import com.gler.assignment.dto.ForecastRequest;
import com.gler.assignment.model.Forecast;
import com.gler.assignment.service.ForecastService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean; // New Import
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultMatcher;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath; // This must be .servlet.result

@WebMvcTest(ForecastController.class)
class ForecastControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean // Replaces @MockBean
	private ForecastService forecastService;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	void testForecastPostSuccess() throws Exception {
		ForecastRequest request = new ForecastRequest();
		request.setAddTemprature(true);
		request.setAddHumidity(true);
		request.setAddWindSpeed(true);

		// We tell the mocked service to return a dummy Forecast object
		when(forecastService.processAndSaveForecast(any())).thenReturn(new Forecast());

		mockMvc.perform(post("/api/v1/forcast")
												.contentType(MediaType.APPLICATION_JSON)
												.content(objectMapper.writeValueAsString(request)))
				.andExpect(status().isOk());
	}

	@Test
	void testForecastMissingParameters() throws Exception {
		// 1. Prepare a request where 'addHumidity' and 'addWindSpeed' are missing (null)
		ForecastRequest partialRequest = new ForecastRequest();
		partialRequest.setAddTemprature(true);
		// addHumidity and addWindSpeed are NOT set, so they are null

		// 2. Perform POST request
		mockMvc.perform(post("/api/v1/forcast")
												.contentType(MediaType.APPLICATION_JSON)
												.content(objectMapper.writeValueAsString(partialRequest)))
				// 3. Assert that it returns 400 Bad Request
				.andExpect(status().isBadRequest());
	}

	@Test
	void testApiUnreachableReturns502() throws Exception {
		ForecastRequest request = new ForecastRequest();
		request.setAddTemprature(true);
		request.setAddHumidity(true);
		request.setAddWindSpeed(true);

		// Mocking the service to throw the exception
		when(forecastService.processAndSaveForecast(any()))
				.thenThrow(new org.springframework.web.client.ResourceAccessException("Connection failed"));

		mockMvc.perform(post("/api/v1/forcast")
												.contentType(MediaType.APPLICATION_JSON)
												.content(objectMapper.writeValueAsString(request)))
				.andExpect(status().isBadGateway()) // 502
				.andExpect(jsonPath("$.status").value(502))
				.andExpect(jsonPath("$.error").value("Upstream API Unreachable"))
				.andExpect(jsonPath("$.message").value("Connection to the upstream is unreachable"));
	}
	@Test
	void testInternalServerErrorFormat() throws Exception {
		ForecastRequest request = new ForecastRequest();
		request.setAddTemprature(true);
		request.setAddHumidity(true);
		request.setAddWindSpeed(true);

		// Force a generic exception
		when(forecastService.processAndSaveForecast(any()))
				.thenThrow(new RuntimeException("Something went wrong internally"));

		mockMvc.perform(post("/api/v1/forcast")
												.contentType(MediaType.APPLICATION_JSON)
												.content(objectMapper.writeValueAsString(request)))
				.andExpect(status().isInternalServerError())
				.andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath("$.timestamp").exists())
				.andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath("$.status").value(500))
				.andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath("$.error").value("Internal Server Error"))
				.andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath("$.message").value("Something went wrong internally"))
				.andExpect(org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath("$.path").value("/api/v1/forcast"));
	}
}
