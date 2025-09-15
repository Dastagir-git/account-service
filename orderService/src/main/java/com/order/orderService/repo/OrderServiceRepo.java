package com.order.orderService.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.order.orderService.dao.BookProduct;

public interface OrderServiceRepo extends JpaRepository<BookProduct, String> {
	
	public BookProduct findByProductName(String productName);
}
