package com.felgoriz.restaurantfinder.infrastructure.adapter.in.rest.controller.exception;

import com.felgoriz.restaurantfinder.domain.Error;
import com.felgoriz.restaurantfinder.domain.exception.InvalidCredentialsException;
import com.felgoriz.restaurantfinder.domain.exception.UserAlreadyRegisteredException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Objects;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(UserAlreadyRegisteredException.class)
  ResponseEntity<?> handleUserAlreadyRegistered(UserAlreadyRegisteredException e) {
    log.error("User already registered error", e);
    return ResponseEntity.status(HttpStatus.CONFLICT).body(Error.builder().message(e.getMessage()).build());
  }

  @ExceptionHandler(InvalidCredentialsException.class)
  ResponseEntity<?> handleInvalidCredentials(InvalidCredentialsException e) {
    log.error("Invalid credentials error", e);
    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Error.builder().message(e.getMessage()).build());
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  ResponseEntity<?> handleRequestValidation(MethodArgumentNotValidException e) {
    log.error("Request validation error", e);
    String message = e.getBindingResult().getFieldErrors().stream().findFirst()
        .filter(error -> Objects.nonNull(error.getDefaultMessage()))
        .map(DefaultMessageSourceResolvable::getDefaultMessage)
        .orElse("Invalid request");
    return ResponseEntity.badRequest().body(Error.builder().message(message).build());
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<?> handleGeneralError(Exception e) {
    log.error("Error", e);
    return ResponseEntity.internalServerError().body(Error.builder().message(e.getMessage()).build());
  }

}
