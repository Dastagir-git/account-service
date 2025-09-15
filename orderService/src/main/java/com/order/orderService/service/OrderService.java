package com.order.orderService.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.order.orderService.dto.OrderResponse;

import lombok.extern.slf4j.Slf4j;

@Service
public class OrderService {
	
	@Autowired
	RestTemplate restTemplate;
	
	@Value("${urlPaths}")
	String urlPaths;

	public String getPaymentResponse(){
		String url = "http://PAYMENT-SERVICE/testPayment";
		ResponseEntity<String> responseEntity=restTemplate.exchange(url, HttpMethod.GET, null, String.class);
		return responseEntity.getBody();
	}
	
	public boolean viweQuantityService(String productName) {
//		String url = "http://localhost:8082/viewQuantity?productName="+productName;
		
	ResponseEntity<OrderResponse> responseEntity=restTemplate.exchange(urlPaths+productName, HttpMethod.GET, null, OrderResponse.class);
	
	if(responseEntity.getStatusCode().equals(HttpStatus.OK)) {
		return responseEntity.getBody().isAvailable();
	}
	else {
		return responseEntity.getBody().isAvailable();

	}
	
	}
}
