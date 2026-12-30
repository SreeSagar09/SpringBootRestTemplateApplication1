package com.app.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class AppServiceImpl implements AppService {

	@Override
	public List<Object> handlerServiceMethod1() {
		return List.of("A", "B", "C");
	}

	@Override
	public Map<String, Object> handlerServiceMethod2() {
		return Map.of("1", "One", "2", "Two");
	}

	@Override
	public Map<String, Object> handlerServiceMethod3() {
		return Map.of("1", "One", "2", "Two", "Alphabets", List.of("A", "B", "C"));
	}
	
	
}
