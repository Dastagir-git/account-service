package com.order.orderService.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderRequest {
	private String productName;
	private String ram;
	private double price;
	private String storage;

	
}


