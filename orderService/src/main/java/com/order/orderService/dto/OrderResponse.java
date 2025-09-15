package com.order.orderService.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderResponse {
	private String productName;
	private String ram;
	private double price;
	private String storage;
	private boolean isAvailable;
}
