package com.felgoriz.restaurantfinder.application.port.in;

import com.felgoriz.restaurantfinder.domain.User;

public interface SignUpUserUseCase {

  User signUpUser(User user);

}
