package com.abdelrahman.shoppingcart.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.abdelrahman.shoppingcart.dtos.requests.AddItemToCart;
import com.abdelrahman.shoppingcart.dtos.responses.ApiResponse;
import com.abdelrahman.shoppingcart.dtos.responses.CartItemResponse;
import com.abdelrahman.shoppingcart.dtos.responses.CartResponse;
import com.abdelrahman.shoppingcart.mappers.CartItemMapper;
import com.abdelrahman.shoppingcart.mappers.CartMapper;
import com.abdelrahman.shoppingcart.models.Cart;
import com.abdelrahman.shoppingcart.models.CartItem;
import com.abdelrahman.shoppingcart.services.CartItemService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/cart-items")
@Tag(name = "CartItem Management")
public class CartItemController {	
	
	private final CartItemService itemService;
	private final CartItemMapper itemMapper;
	private final CartMapper mapper;

	@PostMapping("/add") 
	@PreAuthorize("hasRole('USER')")
	@Operation(summary = "Add Item to cart")
	public ResponseEntity<ApiResponse<CartResponse>> addItemToCart(
	        @RequestParam(required = false) Long cartId, 
	        @RequestBody@Valid AddItemToCart itemRequest) {
	    
		Cart cart = itemService.addItemToCart(
	            itemRequest.getProductId(), 
	            cartId,                     
	            itemRequest.getQuantity()   
	    );
	    
	    CartResponse response = mapper.toCartResponse(cart);
	    return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(200, "Item added successfully", response));
	}
	
	@PutMapping("/{cartId}/items/{itemId}/remove") 
	@PreAuthorize("hasRole('USER')")
	@Operation(summary = "Remove item from cart")
	public ResponseEntity<ApiResponse<CartResponse>> removeItemFromCart(
			@PathVariable Long cartId,
			@PathVariable Long itemId,
			@RequestParam int removedCount){
	    
	    Cart cart = itemService.removeItemFromCart(
	    		cartId,
	    		itemId,
	    		removedCount);
	    
	    CartResponse response = mapper.toCartResponse(cart);
	    // "Item updated or removed"
	    return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(200, "Item removed successfully", response));
	}
	
	@PutMapping("/{cartId}/items/{itemId}/update") 
	@PreAuthorize("hasRole('USER')")
	@Operation(summary = "Update item quantity")
	public ResponseEntity<ApiResponse<CartResponse>> updateItemQuantity(
			@PathVariable Long cartId,
			@PathVariable Long itemId,
			@RequestParam int newQuantity){
	    
	    Cart cart = itemService.updateItemQuantity(
	    		cartId,
	    		itemId,
	    		newQuantity);
	    
	    CartResponse response = mapper.toCartResponse(cart);
	    return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(200, "Item quantity updated successfully", response));
	}
	@PreAuthorize("hasAnyRole('USER','ADMIN')")
	@GetMapping("/cart/{cartId}/product/{productId}")
	@Operation(summary = "Get Cart item")
	public ResponseEntity<?> getCartItem(
			@PathVariable Long cartId,
			@PathVariable Long productId){
		CartItem item = itemService.getCartItem(cartId, productId);
		CartItemResponse response = itemMapper.toCartItemResponse(item);
		return ResponseEntity.status(HttpStatus.OK).body(ApiResponse.success(200, "Item fetched successfully", response));
	}

}
