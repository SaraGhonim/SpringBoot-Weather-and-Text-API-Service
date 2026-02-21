package com.gler.assignment;

import org.junit.jupiter.api.Test;

import com.gler.assignment.service.TextReplaceService;

import static org.junit.jupiter.api.Assertions.*;

class TextReplaceServiceTest {

	private final TextReplaceService service = new TextReplaceService();

	@Test
	void testReplaceText_Success() {
		// Test with a standard word
		String result = service.replaceTextLogic("elephant");
		assertEquals("*lephan$", result);
	}

	@Test
	void testReplaceText_ExactlyTwoChars() {
		// Test with exactly 2 characters should return empty string
		String result = service.replaceTextLogic("it");
		assertEquals("", result);
	}

	@Test
	void testReplaceText_TooShort_ThrowsException() {
		// Test with 1 character should throw IllegalArgumentException
		Exception exception = assertThrows(IllegalArgumentException.class, () -> {
			service.replaceTextLogic("a");
		});

		assertEquals("Text must be at least 2 characters long", exception.getMessage());
	}

	@Test
	void testReplaceText_Null_ThrowsException() {
		// Test with null should throw IllegalArgumentException
		assertThrows(IllegalArgumentException.class, () -> {
			service.replaceTextLogic(null);
		});
	}
}
