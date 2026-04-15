package com.felgoriz.restaurantfinder.application.port.out.security;

import com.felgoriz.restaurantfinder.domain.User;

public interface TokenGenerator {

  String generate(User user);

  String getSubject(String accessToken);

}
