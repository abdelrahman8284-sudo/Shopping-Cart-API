package com.abdelrahman.shoppingcart.dtos.responses;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse <T>{

	private int status;
	private boolean success;
	private String message;
	private T data;
	private String error;
	private List<String> details;
	
	@Builder.Default
	private LocalDateTime timestamp = LocalDateTime.now();
	/*
	  
	  
	  
	  
	  
	  
	*/
	// success with data
	public static <T> ApiResponse<T> success(int status,String message,T data){
		return ApiResponse.<T>builder()
				.status(status)
				.message(message)
				.success(true)
				.build();
	}
	
	// success without data
	public static <T> ApiResponse<T> success(int status,String message){
		return ApiResponse.<T>builder()
				.status(status)
				.message(message)
				.success(true)
				.build();
	}
	
	// error without details
	public static <T> ApiResponse<T> error(int status,String message,String error){
		return ApiResponse.<T>builder()
				.status(status)
				.message(message)
				.error(error)
				.success(false)
				.build();
	}
	
	// error with details(validation error)
	public static <T> ApiResponse<T> error(int status,String message,String error,List<String>details){
		return ApiResponse.<T>builder()
				.status(status)
				.message(message)
				.error(error)
				.success(false)
				.details(details)
				.build();
	}

}
