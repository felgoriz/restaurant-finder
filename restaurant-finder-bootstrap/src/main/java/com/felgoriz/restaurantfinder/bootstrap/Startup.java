package com.felgoriz.restaurantfinder.bootstrap;

import com.felgoriz.restaurantfinder.infrastructure.config.SpringAppConfig;
import org.springframework.boot.SpringApplication;

public class Startup {

  public static void main(String[] args) {
    SpringApplication.run(SpringAppConfig.class, args);
  }

}
