package com.gler.assignment;

import com.gler.assignment.controller.TextReplaceController;
import com.gler.assignment.service.TextReplaceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TextReplaceController.class)
class TextReplaceControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockitoBean
	private TextReplaceService textReplaceService;

	@Test
	void testVaryingLengths() throws Exception {
		when(textReplaceService.replaceTextLogic("elephant")).thenReturn("*lephan$");
		when(textReplaceService.replaceTextLogic("abc")).thenReturn("*b$");

		mockMvc.perform(get("/replace").param("text", "elephant"))
				.andExpect(status().isOk())
				.andExpect(content().string("*lephan$"));

		mockMvc.perform(get("/replace").param("text", "abc"))
				.andExpect(status().isOk())
				.andExpect(content().string("*b$"));
	}

	@Test
	void testEdgeCases() throws Exception {
		when(textReplaceService.replaceTextLogic("hi")).thenReturn("");
		mockMvc.perform(get("/replace").param("text", "hi"))
				.andExpect(status().isOk())
				.andExpect(content().string(""));

		when(textReplaceService.replaceTextLogic("a"))
				.thenThrow(new IllegalArgumentException("Text must be at least 2 characters long"));

		mockMvc.perform(get("/replace").param("text", "a"))
				.andExpect(status().isBadRequest());
	}

	@Test
	void testReplaceErrorFormat() throws Exception {
		when(textReplaceService.replaceTextLogic(anyString()))
				.thenThrow(new IllegalArgumentException("Text must be at least 2 characters long"));

		mockMvc.perform(get("/replace").param("text", "a"))
				.andExpect(status().isBadRequest())
				.andExpect(jsonPath("$.status").value(400))
				.andExpect(jsonPath("$.error").value("Bad Request"))
				.andExpect(jsonPath("$.message").value("Text must be at least 2 characters long"))
				.andExpect(jsonPath("$.path").value("/replace"))
				.andExpect(jsonPath("$.timestamp").exists());
	}
}
