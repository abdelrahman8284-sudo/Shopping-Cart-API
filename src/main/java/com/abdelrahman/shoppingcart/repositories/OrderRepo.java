package com.abdelrahman.shoppingcart.repositories;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.abdelrahman.shoppingcart.enums.OrderStatus;
import com.abdelrahman.shoppingcart.models.Order;

@Repository
public interface OrderRepo  extends JpaRepository<Order, Long>{

	List<Order> findByUserId(Long userId);
	@Query("SELECT o FROM Order o WHERE (:status IS NULL OR o.orderStatus = :status)")
	Page<Order> findAllByStatus(@Param("status") OrderStatus status, Pageable pageable);
}
