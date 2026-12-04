package com.abdelrahman.shoppingcart.controllers;

import java.nio.file.AccessDeniedException;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.abdelrahman.shoppingcart.dtos.responses.ApiResponse;
import com.abdelrahman.shoppingcart.dtos.responses.OrderResponse;
import com.abdelrahman.shoppingcart.enums.OrderStatus;
import com.abdelrahman.shoppingcart.mappers.OrderMapper;
import com.abdelrahman.shoppingcart.models.Order;
import com.abdelrahman.shoppingcart.security.dtos.UserPrinciple;
import com.abdelrahman.shoppingcart.services.OrderService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
@Tag(name = "Order Management")
public class OrderController {

	private final OrderService orderService;
	private final OrderMapper mapper;
	
	private Long getCurrentUserId() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		UserPrinciple user = (UserPrinciple) auth.getPrincipal();
		return  user.getId();
	}
	
	@PostMapping
	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	@Operation(summary = "Create Order")
    public ResponseEntity<ApiResponse<OrderResponse>> createOrder() {       
        Order order = orderService.placeOrder(getCurrentUserId());
        OrderResponse response = mapper.toOrderResponse(order);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(201, "Item order Success!",response));
    }
	
    @GetMapping("/{orderId}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @Operation(summary = "Get Order")
    public ResponseEntity<ApiResponse<OrderResponse>> getOrder(
            @PathVariable Long orderId) {

        Order order = orderService.getOrderById(orderId);

        OrderResponse response = mapper.toOrderResponse(order);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success(
                        200,
                        "Order found successfully",
                        response
                ));
    }

    @GetMapping("/my")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @Operation(summary = "Get my orders")
    public ResponseEntity<ApiResponse<List<OrderResponse>>> getUserOrders()
            throws AccessDeniedException {

        List<Order> orders =
                orderService.getUserOrders(getCurrentUserId());

        List<OrderResponse> response =
                mapper.toListOrderResponse(orders);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success(
                        200,
                        "Orders found successfully",
                        response
                ));
    }

    @GetMapping("/users/{userId}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Get user Orders (Admin)")
    public ResponseEntity<ApiResponse<List<OrderResponse>>> getUserOrdersByAdmin(
            @PathVariable Long userId) throws AccessDeniedException {

        List<Order> orders = orderService.getUserOrders(userId);

        List<OrderResponse> response =
                mapper.toListOrderResponse(orders);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success(
                        200,
                        "Orders found successfully",
                        response
                ));
    }

    @PatchMapping("/{orderId}/ship")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Ship Order (Admin)")
    public ResponseEntity<ApiResponse<Void>> shipOrder(
            @PathVariable Long orderId) {

        orderService.shipOrder(orderId);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success(
                        200,
                        "Order shipped successfully"
                ));
    }

    @PatchMapping("/{orderId}/deliver")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Deliver Order (Admin)")
    public ResponseEntity<ApiResponse<Void>> deliverOrder(
            @PathVariable Long orderId) {

        orderService.deliverOrder(orderId);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success(
                        200,
                        "Order delivered successfully"
                ));
    }

    @PatchMapping("/{orderId}/cancel")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    @Operation(summary = "Cancel Order")
    public ResponseEntity<ApiResponse<Void>> cancelOrder(
            @PathVariable Long orderId) {

        orderService.cancelOrder(orderId);

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success(
                        200,
                        "Order cancelled successfully"
                ));
    }
    @PreAuthorize("hasRole('ADMIN'))")
    @GetMapping()
    public ResponseEntity<ApiResponse<Page<OrderResponse>>> getAllOrders(
    		@RequestParam(defaultValue = "0") int pageNumber,
    		@RequestParam(defaultValue = "5") int pageSize,
    		@RequestParam(defaultValue = "orderDate") String sortBy,
    		@RequestParam(defaultValue = "DESC") String direction,
    		@RequestParam OrderStatus status
    		){
    	
    	Page<Order> page = orderService.getAllOrders(pageNumber, pageSize, sortBy, direction, status);
    	Page<OrderResponse> response = page.map(order->mapper.toOrderResponse(order));
    	return ResponseEntity
    			.status(HttpStatus.OK)
    			.body(ApiResponse.success(200, "Order fetched successfully",response ));
    }
	
}
