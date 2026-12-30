package com.app.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.service.AppService;

@RestController
@RequestMapping(path = "/app")
public class AppController {
	
	@Autowired
	private AppService appService;
	
	@GetMapping(path = "/handlerMethod1")
	public ResponseEntity<List<Object>> handlerMethod1(){
		ResponseEntity<List<Object>> responseEntity = null;
		try {
			List<Object> list = appService.handlerServiceMethod1();
			
			responseEntity = new ResponseEntity<List<Object>>(list, HttpStatus.OK);
		} catch (Exception e) {
			responseEntity = new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return responseEntity;
	}
	
	@GetMapping(path = "/handlerMethod2")
	public ResponseEntity<Map<String, Object>> handlerMethod2(){
		ResponseEntity<Map<String, Object>> responseEntity = null;
		try {
			Map<String, Object> map = appService.handlerServiceMethod2();
			
			responseEntity = new ResponseEntity<Map<String, Object>>(map, HttpStatus.OK);
		} catch (Exception e) {
			responseEntity = new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return responseEntity;
	}
	
	@GetMapping(path = "/handlerMethod3")
	public ResponseEntity<Map<String, Object>> handlerMethod3(){
		ResponseEntity<Map<String, Object>> responseEntity = null;
		try {
			Map<String, Object> map = appService.handlerServiceMethod3();
			
			responseEntity = new ResponseEntity<Map<String, Object>>(map, HttpStatus.OK);
		} catch (Exception e) {
			responseEntity = new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
		return responseEntity;
	}
}
