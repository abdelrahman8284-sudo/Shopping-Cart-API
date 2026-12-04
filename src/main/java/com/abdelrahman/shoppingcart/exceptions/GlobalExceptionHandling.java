package com.abdelrahman.shoppingcart.exceptions;

import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.abdelrahman.shoppingcart.dtos.responses.ApiResponse;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.log4j.Log4j2;

@RestControllerAdvice
@Log4j2
public class GlobalExceptionHandling extends ResponseEntityExceptionHandler {

	@ExceptionHandler(RecordNotFoundException.class)
	public ResponseEntity<?> handlingRecordNotFound(RecordNotFoundException ex,HttpServletRequest http){		
		ApiResponse<Void> response = ApiResponse.error(
				HttpStatus.NOT_FOUND.value(),
				ex.getMessage(), HttpStatus.NOT_FOUND.toString()
				);
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}
	
//	@ExceptionHandler(RuntimeException.class)
//	public ResponseEntity<?> handlingRuntimeException(RuntimeException ex,HttpServletRequest http){
//		ApiResponse<Void> response = ApiResponse.error(500, ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR.toString());
//		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
//	}
//	

	@Override
	protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
	        HttpHeaders headers, HttpStatusCode status, WebRequest request) {
	    
	    List<String> errors = new ArrayList<>();
	    ex.getBindingResult().getFieldErrors().forEach(f -> errors.add(f.getDefaultMessage()));
	    ex.getBindingResult().getGlobalErrors().forEach(o -> errors.add(o.getDefaultMessage()));
	    
	    //String path = ((ServletWebRequest)request).getRequest().getRequestURI();
//
//	    ErrorResponseDto errorResponse = new ErrorResponseDto(
//	            "Validation Error",
//	            errors,
//	            path,
//	            status.value() 
//	            );
	    
		ApiResponse<Void> response = ApiResponse.error(status.value(), "Input validation failed, please check the provided fields",status.toString(), errors);
	    return new ResponseEntity<>(response, headers, status);
	}
	
	@ExceptionHandler(ConstraintViolationException.class)
	public ResponseEntity<Object> handleConstraintViolation(ConstraintViolationException ex, WebRequest request) {
	    List<String> errors = new ArrayList<>();
	    ex.getConstraintViolations().forEach(violation -> {
	        errors.add(violation.getPropertyPath() + ": " + violation.getMessage());
	    });
	    
	    ApiResponse<Void> response = 
	    		ApiResponse.error(HttpStatus.BAD_REQUEST.value(),
	    				"Parameter Validation Error","BAD_REQUEST",errors);

	    return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	}

	
	@ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleGlobalException(Exception ex, HttpServletRequest http) {

        ApiResponse<Void> response = ApiResponse.error(500, "An unexpected error occurred. Please try again later.", HttpStatus.INTERNAL_SERVER_ERROR.toString());
        log.error("Unexpected error:",ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
	
	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<?> handleDataIntegrity(DataIntegrityViolationException ex, HttpServletRequest http) {

	    ApiResponse<Void> response = ApiResponse.error(409,"Database constraint violation: duplicate entry or related records exist." ,"DATABASE_CONFLICT");
	    log.error("Database conflict:",ex);
	    return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
	}
	
	@ExceptionHandler(BadCredentialsException.class)
	public ResponseEntity<?> handleBadCredentialsException(BadCredentialsException ex ){
		
		ApiResponse<Void> response = ApiResponse.error(401, "Ivalid Username or Password", HttpStatus.UNAUTHORIZED.toString());
		return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
	}
	
	@ExceptionHandler(AuthorizationDeniedException.class)
	public ResponseEntity<?> handleAuthorizationDeniedException(AuthorizationDeniedException ex){

		ApiResponse<Void> response = ApiResponse.error(403, "This user is not allowed", HttpStatus.FORBIDDEN.toString());

		return new ResponseEntity<>(response,HttpStatus.FORBIDDEN);
	}
	
	@ExceptionHandler(IllegalOrderStateException.class)
	public ResponseEntity<?> handleIllegalOrderStateException(IllegalOrderStateException ex){
		
		ApiResponse<Void> response = ApiResponse.error(400, ex.getMessage(), HttpStatus.BAD_REQUEST.toString());
		
		return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(InsufficientStockException.class)
	public ResponseEntity<?> handleInsufficientStockException(InsufficientStockException ex){

		ApiResponse<Void> response = ApiResponse.error(409, ex.getMessage(), HttpStatus.CONFLICT.toString());
		return new ResponseEntity<>(response,HttpStatus.CONFLICT);
	}
	
	@ExceptionHandler(AlreadyExistsException.class)
	public ResponseEntity<?> handleAlreadyExistsException(AlreadyExistsException ex){
		ApiResponse<Void> response = ApiResponse.error(409, ex.getMessage(), HttpStatus.CONFLICT.toString());
		return new ResponseEntity<>(response,HttpStatus.CONFLICT);
	}
	
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<ApiResponse<Void>> handleIllegalArgumentException(IllegalArgumentException ex) {
	    ApiResponse<Void> response = ApiResponse.error(
	            HttpStatus.BAD_REQUEST.value(),
	            ex.getMessage(),
	            HttpStatus.BAD_REQUEST.toString()
	    );
	    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
	}
}
