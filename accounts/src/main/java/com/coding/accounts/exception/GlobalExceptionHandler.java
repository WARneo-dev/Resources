package com.coding.accounts.exception;

import com.coding.accounts.dto.ErrorResponseDto;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        Map<String,String> validationsErrors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(error -> validationsErrors.put(((FieldError)error).getField(), error.getDefaultMessage()));
        return new ResponseEntity<>(validationsErrors, HttpStatus.BAD_REQUEST);
    }

    /**
     * Handles any other type of exception thrown by the application.
     * <p>
     * If the application throws any other type of exception, this method will
     * catch it and return a ResponseEntity containing an ErrorResponseDto with
     * the error details. The status of the response will be set to INTERNAL_SERVER_ERROR.
     * </p>
     *
     * @param exception the exception thrown by the application
     * @param webRequest the current web request
     * @return a ResponseEntity containing an ErrorResponseDto with error details
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> handleGlobalExceptions(Exception exception, WebRequest webRequest) {
        // Create an ErrorResponseDto containing the error details
        ErrorResponseDto errorResponse = new ErrorResponseDto(
                webRequest.getDescription(false), // Get the web request description
                HttpStatus.INTERNAL_SERVER_ERROR, // Set the HTTP status as INTERNAL_SERVER_ERROR
                exception.getMessage(), // Retrieve the exception message
                LocalDateTime.now() // Set the current time for the error
        );

        // Return a ResponseEntity with the error details and INTERNAL_SERVER_ERROR status
        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    /**
     * Handles CustomerAlreadyExistsExceptions thrown by the application.
     *
     * @param exception the exception thrown when a customer already exists
     * @param webRequest the current web request
     * @return a ResponseEntity containing an ErrorResponseDto with error details
     */
    @ExceptionHandler(CustomerAlreadyExistsExceptions.class)
    public ResponseEntity<ErrorResponseDto> handleCustomerAlreadyExistsExceptions(CustomerAlreadyExistsExceptions exception, WebRequest webRequest) {
        // Create an ErrorResponseDto containing the error details
        ErrorResponseDto errorResponse = new ErrorResponseDto(
                webRequest.getDescription(false), // Get the web request description
                HttpStatus.BAD_REQUEST, // Set the HTTP status as BAD_REQUEST
                exception.getMessage(), // Retrieve the exception message
                LocalDateTime.now() // Set the current time for the error
        );

        // Return a ResponseEntity with the error details and BAD_REQUEST status
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    /**
     * Handles ResourceNotFoundExceptions thrown by the application.
     * <p>
     * If the application throws a ResourceNotFoundException, this method will
     * catch it and return a ResponseEntity containing an ErrorResponseDto with
     * the error details. The status of the response will be set to NOT_FOUND.
     * </p>
     *
     * @param exception the exception thrown when a resource is not found
     * @param webRequest the current web request
     * @return a ResponseEntity containing an ErrorResponseDto with error details
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleResourceNotFoundExceptions(ResourceNotFoundException exception, WebRequest webRequest) {
        // Create an ErrorResponseDto containing the error details
        ErrorResponseDto errorResponse = new ErrorResponseDto(
                webRequest.getDescription(false), // Get the web request description
                HttpStatus.NOT_FOUND, // Set the HTTP status as NOT_FOUND
                exception.getMessage(), // Retrieve the exception message
                LocalDateTime.now() // Set the current time for the error
        );

        // Return a ResponseEntity with the error details and NOT_FOUND status
        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }

}
