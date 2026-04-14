package com.felgoriz.restaurantfinder.infrastructure.adapter.in.rest.controller;

import com.felgoriz.restaurantfinder.application.port.in.SignInUserUseCase;
import com.felgoriz.restaurantfinder.domain.Token;
import com.felgoriz.restaurantfinder.infrastructure.adapter.in.rest.model.SignInUserRequest;
import com.felgoriz.restaurantfinder.infrastructure.adapter.in.rest.model.SignInUserResponse;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class SignInUserController {

  private final SignInUserUseCase signInUserUseCase;

  @PostMapping("/api/auth/signin")
  @ResponseStatus(HttpStatus.OK)
  public SignInUserResponse signInUser(@Valid @RequestBody SignInUserRequest request) {
    Token token = signInUserUseCase.signInUser(SignInUserRequest.toCredential(request));
    return SignInUserResponse.fromToken(token);
  }

}
