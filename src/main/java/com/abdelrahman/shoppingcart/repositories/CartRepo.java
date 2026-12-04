package com.abdelrahman.shoppingcart.repositories;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.abdelrahman.shoppingcart.models.Cart;

@Repository
public interface CartRepo extends JpaRepository<Cart, Long> {

	Cart findByUserId(Long userId);
	@Query(value = "SELECT c FROM Cart c WHERE (c.totalAmount > 0)")
	Page<Cart> findAll(Pageable page);
}
