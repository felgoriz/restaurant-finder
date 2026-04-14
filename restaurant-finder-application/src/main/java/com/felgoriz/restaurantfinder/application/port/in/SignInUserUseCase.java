package com.felgoriz.restaurantfinder.application.port.in;

import com.felgoriz.restaurantfinder.domain.Credential;
import com.felgoriz.restaurantfinder.domain.Token;

public interface SignInUserUseCase {

  Token signInUser(Credential credential);

}
