package com.gler.assignment.service;

import org.springframework.stereotype.Service;

@Service
public class TextReplaceService {

	public String replaceTextLogic(String text) {
		// Validation check
		if (text == null || text.length() < 2) {
			throw new IllegalArgumentException("Text must be at least 2 characters long");
		}

		// Handle case with exactly 2 characters
		if (text.length() == 2) {
			return "";
		}

		// Core replacement logic
		String middle = text.substring(1, text.length() - 1);
		return "*%s$".formatted(middle);
	}
}
