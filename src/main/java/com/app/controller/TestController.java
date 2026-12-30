package com.app.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.app.service.TestService;

@RestController
@RequestMapping(path = "/test")
public class TestController {
	
	@Autowired
	private TestService testService;
	
	@GetMapping(path = "/doTesting")
	public ResponseEntity<Map<String, Object>> doTesting(){
		ResponseEntity<Map<String, Object>> responseEntity = null;
		try {
			testService.doTesting();
			
			responseEntity = new ResponseEntity<Map<String,Object>>(Map.of("description", "success"), HttpStatus.OK);
		} catch (Exception e) {
			responseEntity = new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return responseEntity;
	}
	
}
