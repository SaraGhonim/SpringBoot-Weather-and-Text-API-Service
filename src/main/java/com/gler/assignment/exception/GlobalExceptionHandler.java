package com.gler.assignment.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.client.ResourceAccessException;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.web.bind.MethodArgumentNotValidException;


@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<Object> handleIllegalArgument(IllegalArgumentException ex, HttpServletRequest request) {
		return buildErrorResponse(
				HttpStatus.BAD_REQUEST,
				"Bad Request",
				ex.getMessage(),
				request
		);
	}
	// 400 Bad Request
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Object> handleValidationExceptions(MethodArgumentNotValidException ex, HttpServletRequest request) {
		return buildErrorResponse(
				HttpStatus.BAD_REQUEST,
				"Bad Request",
				"Missing parameters in the request body",
				request
		);
	}
	// 502 Upstream API Unreachable
	@ExceptionHandler(ResourceAccessException.class)
	public ResponseEntity<Object> handleUpstreamError(HttpServletRequest request) {
		return buildErrorResponse(
				HttpStatus.BAD_GATEWAY,
				"Upstream API Unreachable",
				"Connection to the upstream is unreachable",
				request
		);
	}

	// 500 Internal Server Error
	@ExceptionHandler(Exception.class)
	public ResponseEntity<Object> handleAllOtherExceptions(Exception ex, HttpServletRequest request) {
		return buildErrorResponse(
				HttpStatus.INTERNAL_SERVER_ERROR,
				"Internal Server Error",
				ex.getMessage(),
				request
		);
	}

	private ResponseEntity<Object> buildErrorResponse(HttpStatus status, String error, String message, HttpServletRequest request) {
		Map<String, Object> body = new LinkedHashMap<>();
		body.put("timestamp", LocalDateTime.now().toString());
		body.put("status", status.value());
		body.put("error", error);
		body.put("message", message);
		body.put("path", request.getRequestURI());

		return new ResponseEntity<>(body, status);
	}
}
