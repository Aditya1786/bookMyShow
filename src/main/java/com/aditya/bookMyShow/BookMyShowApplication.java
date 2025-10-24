package com.aditya.bookMyShow;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.aditya")
public class BookMyShowApplication {

  public static void main(String[] args) {
    SpringApplication.run(BookMyShowApplication.class, args);
  }
}
