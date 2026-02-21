# Weather Forecast & Text Processor API

A Spring Boot 3.5.5 application that provides two main features: a text transformation tool and a weather forecast aggregator that integrates with the Open-Meteo external API and stores data in an H2 database.

## Features

### 1. Text Transformation (`/replace`)

* **Endpoint:** `GET /replace?text={string}`
* **Logic:** Replaces the first character with `*` and the last character with `$`.
* **Validation:** Minimum length of 2 characters. Returns an empty string for exactly 2 characters.
* **Custom Error Handling:** Returns a standardized JSON error format for invalid inputs.

### 2. Weather Forecast Aggregator (`/forcast`)

* **Endpoint:** `POST /api/v1/forcast`
* **External Integration:** Fetches 7-day hourly data from **Open-Meteo API**.
* **Data Processing:** Calculates the **Maximum** temperature, humidity, and wind speed based on user preferences.
* **Persistence:** Saves the calculated maximums and the current date into an **H2 In-Memory Database**.
* **Resilience:** Handles cases where the upstream API is unreachable by returning a `502 Bad Gateway`.

---

## Tech Stack

* **Java 17**
* **Spring Boot 3.5.5**
* **Spring Data JPA** (Persistence)
* **H2 Database** (In-memory storage)
* **Jakarta Validation** (Input constraints)
* **JUnit 5 & Mockito** (Testing)

---

## Architecture

The project follows a clean, layered architecture:

* **Controller Layer:** Handles HTTP requests and input validation.
* **Service Layer:** Contains business logic (Text replacement and Max value calculations).
* **Repository Layer:** Manages interaction with the H2 database.
* **Global Exception Handler:** Centralized component to ensure all errors return a consistent JSON format.

---

## Error Response Format

All errors (400, 500, 502) follow this specific structure:

```json
{
  "timestamp": "2026-02-21T21:30:00.123456",
  "status": 502,
  "error": "Upstream API Unreachable",
  "message": "Connection to the upstream is unreachable",
  "path": "/api/v1/forcast"
}

```

---

## Getting Started

### Prerequisites

* JDK 17
* Maven 3.x

### Running the Application

1. Clone the repository.
2. Run the application using Maven:
```bash
mvn spring-boot:run

```


3. The server will start at `http://localhost:8080`.

### H2 Database Console

You can view the saved forecast data by visiting:

* **URL:** `http://localhost:8080/h2-console`
* **JDBC URL:** `jdbc:h2:mem:testdb`
* **User:** `sara`
* **Password:** `password`

---

## Testing

The project includes unit and integration tests covering all layers.

To run the tests:

```bash
mvn test

```

---

## API Examples

**Request:**
`POST /api/v1/forcast`

```json
{
  "addTemprature": true,
  "addHumidity": true,
  "addWindSpeed": false
}

```

**Response:**
`200 OK`

```json
{
  "date": "2026-02-21",
  "maxTemperature": 12.5,
  "maxHumidity": 88.0,
  "maxWindSpeed": null
}

```

---
