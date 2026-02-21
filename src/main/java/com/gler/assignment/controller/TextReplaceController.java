package com.gler.assignment.controller;

import com.gler.assignment.service.TextReplaceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TextReplaceController {

	@Autowired
	private TextReplaceService textReplaceService;

	@GetMapping("/replace")
	public ResponseEntity<String> replaceText(@RequestParam(required = false) String text) {

		String result = textReplaceService.replaceTextLogic(text);
		return ResponseEntity.ok(result);
	}
}
