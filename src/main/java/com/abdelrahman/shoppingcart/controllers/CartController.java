package com.abdelrahman.shoppingcart.controllers;

import java.math.BigDecimal;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.abdelrahman.shoppingcart.dtos.responses.ApiResponse;
import com.abdelrahman.shoppingcart.dtos.responses.CartResponse;
import com.abdelrahman.shoppingcart.mappers.CartMapper;
import com.abdelrahman.shoppingcart.models.Cart;
import com.abdelrahman.shoppingcart.security.dtos.UserPrinciple;
import com.abdelrahman.shoppingcart.services.CartService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/carts")
@RequiredArgsConstructor
@Tag(name = "Cart Management")
public class CartController {

	private final CartService cartService;
	private final CartMapper mapper;
	
	private Long getCurrentUserId() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		UserPrinciple user = (UserPrinciple) auth.getPrincipal();
		return  user.getId();
	}
	@GetMapping("/{cartId}")
	@PreAuthorize("hasRole('ADMIN')")
	@Operation(summary = "Get Cart by Id (Only Admin)")
    public ResponseEntity<ApiResponse<CartResponse>> getCart( @PathVariable Long cartId){        
        Cart cart = cartService.getCart(cartId);
        CartResponse response = mapper.toCartResponse(cart);
        return ResponseEntity
        		.status(HttpStatus.OK)
        		.body(ApiResponse.success(200, "Get Cart Successfully",response));
    }
	 
	@DeleteMapping("/{cartId}") 
	@Operation(summary = "Clear Cart by Id")
	public ResponseEntity<ApiResponse<CartResponse>> clearCart(@PathVariable Long cartId) {
		Cart cart = cartService.clearCart(cartId);
		CartResponse response = mapper.toCartResponse(cart);
		return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(200, "The cart has been successfully cleared", response));
	}
	@GetMapping("/{cartId}/total-price")
	@Operation(summary = "Get total amount of Cart by cartId")
	public ResponseEntity<ApiResponse<?>> getTotalAmount(@PathVariable Long cartId) {

        BigDecimal totalPrice = cartService.getTotalAmount(cartId);
        return ResponseEntity
        		.status(HttpStatus.OK)
        		.body(ApiResponse.success(200,"Total price fetched successfully",totalPrice));
	}
	
	@GetMapping("/my-cart")
	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	@Operation(summary = "Get Cart (my cart)")
    public ResponseEntity<ApiResponse<CartResponse>> getCurrentCart() {
        Cart cart = cartService.getCartByUserId(getCurrentUserId());
        CartResponse response = mapper.toCartResponse(cart);
        return ResponseEntity
        		.status(HttpStatus.OK)
        		.body(ApiResponse.success(200,"Total price fetched successfully",response));

    }
	
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping("")
	public ResponseEntity<ApiResponse<Page<CartResponse>>> getAllCarts(
			@RequestParam(defaultValue = "0") int pageNumber,
			@RequestParam(defaultValue = "5") int pageSize,
			@RequestParam(defaultValue = "ASC") String sortType,
			@RequestParam(defaultValue = "id") String sortBy){
			
			Page<CartResponse> carts =
					cartService.getAllCarts(pageSize,pageNumber,sortBy,sortType)		
					.map(cart->mapper.toCartResponse(cart));
			return ResponseEntity
					.status(HttpStatus.OK)
					.body(ApiResponse.success(200,"All carts fetched successfully",carts));
	}
}
