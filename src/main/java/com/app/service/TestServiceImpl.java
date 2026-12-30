package com.app.service;

import java.net.URI;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class TestServiceImpl implements TestService {
	
	@Autowired
	private RestTemplate restTemplate;
	
	@Override
	public void doTesting() throws Exception {
		try {
			URI uri1 = new URI("http://localhost:8080/SpringBootRestTemplateApplication1/app/handlerMethod1");
			RequestEntity<?> requestEntity1 = new RequestEntity<>(HttpMethod.GET, uri1);
			
			ResponseEntity<List> responseEntity1 = restTemplate.exchange(requestEntity1, List.class);
			System.out.println("StatusCode: "+responseEntity1.getStatusCodeValue()+", ResponseBody: "+responseEntity1.getBody());
		
			
			URI uri2 = new URI("http://localhost:8080/SpringBootRestTemplateApplication1/app/handlerMethod2");
			RequestEntity<?> requestEntity2 = new RequestEntity<>(HttpMethod.GET, uri2);
			
			ResponseEntity<Map> responseEntity2 = restTemplate.exchange(requestEntity2, Map.class);
			System.out.println("StatusCode: "+responseEntity2.getStatusCode().value()+", StatusName: "+responseEntity2.getStatusCode().name()+", ResponseBody: "+responseEntity2.getBody());
			
			
			URI uri3 = new URI("http://localhost:8080/SpringBootRestTemplateApplication1/app/handlerMethod3");
			RequestEntity<?> requestEntity3 = new RequestEntity<>(HttpMethod.GET, uri3);
			
			ResponseEntity<Map> responseEntity3 = restTemplate.exchange(requestEntity3, Map.class);
			System.out.println("StatusCode: "+responseEntity3.getStatusCode().value()+", StatusName: "+responseEntity3.getStatusCode().name()+", ResponseBody: "+responseEntity3.getBody());
		
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

}
