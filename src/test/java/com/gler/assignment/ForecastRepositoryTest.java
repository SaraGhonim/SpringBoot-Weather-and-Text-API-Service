package com.gler.assignment.repository;

import com.gler.assignment.model.Forecast;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest // This starts a minimal Spring context with an H2 database
class ForecastRepositoryTest {

	@Autowired
	private ForecastRepository repository;

	@Test
	void testSaveAndFindForecast() {
		// 1. Create a dummy Forecast object
		Forecast forecast = new Forecast();
		LocalDate today = LocalDate.now();
		forecast.setDate(today);
		forecast.setMaxTemperature(30.5);
		forecast.setMaxHumidity(60.0);
		forecast.setMaxWindSpeed(15.2);

		// 2. Save it to the H2 database
		repository.save(forecast);

		// 3. Try to find it by its ID (the date)
		Optional<Forecast> found = repository.findById(today);

		// 4. Assertions to prove it worked
		assertTrue(found.isPresent(), "Forecast should be found in database");
		assertEquals(30.5, found.get().getMaxTemperature());
		assertEquals(today, found.get().getDate());
	}

	@Test
	void testUpdateExistingForecast() {
		LocalDate today = LocalDate.now();

		// Save initial version
		Forecast forecast = new Forecast();
		forecast.setDate(today);
		forecast.setMaxTemperature(20.0);
		repository.save(forecast);

		// Update the temperature
		forecast.setMaxTemperature(35.0);
		repository.save(forecast); // In JPA, save() on an existing ID performs an UPDATE

		// Verify the update
		Forecast updated = repository.findById(today).get();
		assertEquals(35.0, updated.getMaxTemperature());
	}
}
