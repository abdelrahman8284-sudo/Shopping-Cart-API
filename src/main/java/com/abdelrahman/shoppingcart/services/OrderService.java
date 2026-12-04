package com.abdelrahman.shoppingcart.services;

import java.util.List;

import org.springframework.data.domain.Page;

import com.abdelrahman.shoppingcart.enums.OrderStatus;
import com.abdelrahman.shoppingcart.models.Order;

public interface OrderService {

	Order placeOrder(Long userId);
	Order getOrderById(Long orderId);
	List<Order> getUserOrders(Long userId);
	void processOrder(Long orderId);
	void shipOrder(Long orderId);
	void deliverOrder(Long orderId);
	void cancelOrder(Long orderId);
	
	Page<Order> getAllOrders(
			int pageNumber,
			int pageSize,
			String sortBy,
			String sortType,
			OrderStatus status);
}
