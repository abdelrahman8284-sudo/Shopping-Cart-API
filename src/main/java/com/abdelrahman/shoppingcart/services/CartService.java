package com.abdelrahman.shoppingcart.services;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.domain.Page;

import com.abdelrahman.shoppingcart.models.Cart;
import com.abdelrahman.shoppingcart.models.User;

public interface CartService {

	//Cart createCartForUser(User user);
//	Cart getOrCreateCart(Long id);
	Cart getOrCreateCart(Long id,User user);

	//	Cart addItemToCart(Long productId,Long cartId,int quantity);
//	Cart removeItemFromCart(Long cartId,Long itemId,int removedCount);
	Cart clearCart(Long cartId);
	BigDecimal getTotalAmount(Long cartId);
	Cart getCart(Long cartId);
	Cart getCartByUserId(Long userId);
	Page<Cart>getAllCarts(int pageSize,int pageNumber,String sortBy,String sortType);
	//List<Cart> getAllCartsContainesItems();
}
