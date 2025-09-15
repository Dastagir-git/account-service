package com.order.orderService.dao;

import lombok.Getter;
import lombok.Setter;

import javax.persistence.Entity;
import javax.persistence.Id;


@Getter
@Setter
@Entity
public class BookProduct {
	@Id
	private String productName;
	private int quantity;
	private int pendingOrders;

}
