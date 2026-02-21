package com.gler.assignment;

import com.gler.assignment.dto.ForecastRequest;
import com.gler.assignment.repository.ForecastRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ForecastIntegrationTest {

	@Autowired
	private TestRestTemplate restTemplate;

	@Autowired
	private ForecastRepository repository;

	@Test
	void testEndToEndForecastFlow() {
		// 1. Prepare Request
		ForecastRequest request = new ForecastRequest();
		request.setAddTemprature(true);
		request.setAddHumidity(true);
		request.setAddWindSpeed(true);

		// 2. Call the real API endpoint
		ResponseEntity<String> response = restTemplate.postForEntity("/api/v1/forcast", request, String.class);

		// 3. Verify HTTP Status
		assertEquals(200, response.getStatusCode().value());

		// 4. Verify the database now has 1 record (proving auto-schema creation worked!)
		assertEquals(1, repository.count());
	}
}
