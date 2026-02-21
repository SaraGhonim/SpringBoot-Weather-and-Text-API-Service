package com.gler.assignment.repository;

import com.gler.assignment.model.Forecast;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;

public interface ForecastRepository extends JpaRepository<Forecast, LocalDate> {
}