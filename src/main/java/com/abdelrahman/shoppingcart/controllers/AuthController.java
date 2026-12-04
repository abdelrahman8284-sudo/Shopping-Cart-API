package com.abdelrahman.shoppingcart.controllers;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abdelrahman.shoppingcart.dtos.requests.UserRequestDto;
import com.abdelrahman.shoppingcart.dtos.responses.ApiResponse;
import com.abdelrahman.shoppingcart.dtos.responses.UserResponse;
import com.abdelrahman.shoppingcart.mappers.UserMapper;
import com.abdelrahman.shoppingcart.security.dtos.UserLogin;
import com.abdelrahman.shoppingcart.security.services.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

	private final AuthService authService;
	private final UserMapper mapper;
	
	@PostMapping("/register")
	public ResponseEntity<ApiResponse<UserResponse>> register(@RequestBody@Valid UserRequestDto dto){
		
		UserResponse response = 
				mapper.toUserResponse(
						authService.register(mapper.toUser(dto))
		);
		return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success(201, "Resgistration Successfully", response));
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody@Valid UserLogin dto){
		
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(ApiResponse
						.success(200, "Login Successfully"
								,authService.login(dto))
						);
	}
//	@PatchMapping("/reset/{id}")
//	public ResponseEntity<?> resetPassword(@PathVariable Long id, @RequestParam String password) {
//		return ResponseEntity.ok(authService.resetPassword(id, password));
//	}
}
