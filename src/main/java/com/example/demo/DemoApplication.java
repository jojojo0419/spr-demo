package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication

// @RestController tells Spring to treat this as a REST API controller so that it can receive and handle HTTP requests
@RestController
public class DemoApplication {
    public static void main(String[] args) {
      SpringApplication.run(DemoApplication.class, args);
    }

	// @GetMapping tells Spring to use our hello() method to answer requests that get sent to the /hello address.
    @GetMapping("/hello")

	// @RequestParam tells Spring to expect a name value in the request, it will use the word "World" by default.
    public String hello(@RequestParam(value = "name", defaultValue = "World") String name) {
      return String.format("Hello %s!", name);
    }

    @GetMapping("/bye")
    public String bye(@RequestParam(value = "name", defaultValue = "World") String name) {
      return String.format("Bye %s!", name);
    }
}
