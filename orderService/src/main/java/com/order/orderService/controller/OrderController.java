package com.order.orderService.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.order.orderService.dao.BookProduct;
import com.order.orderService.dto.OrderRequest;
import com.order.orderService.repo.OrderServiceRepo;
import com.order.orderService.service.OrderService;

import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
public class OrderController {
	
	@Autowired
	OrderService orderService;
	
	@Autowired
	OrderServiceRepo repo;

	@GetMapping("/testOrder")
	public String test(){
		return "Response from OrderController "+orderService.getPaymentResponse();
	}
	
	@PostMapping("/viewQuantity")
	public String viewQuantity(@RequestBody OrderRequest orderRequest) {
		boolean res=orderService.viweQuantityService(orderRequest.getProductName());
		log.info("Response :: {}",res);
		BookProduct bookProduct = repo.findByProductName(orderRequest.getProductName());
		log.info("Response :: {} :: BookProduct response :: {}",res,bookProduct);
		if( res) {
			return "Product Available";
		}
		else {
			return "Product not Available";
		}
	}
}
