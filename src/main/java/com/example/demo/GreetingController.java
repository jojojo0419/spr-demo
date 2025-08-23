package com.example.demo;

import java.util.List;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingController {
    
    private static final String template = "Hello, %s!";
    private final AtomicLong counter = new AtomicLong();

    // Make a list to stack up objects when there're request
    private final List<Greeting> greetings = new ArrayList<>();

    @GetMapping("/greeting")
    public Greeting greeting(@RequestParam(defaultValue = "World") String name) {
        Greeting g = new Greeting(counter.incrementAndGet(), String.format(template, name));
        greetings.add(g); // add to the list
        return g; // return the object
    }

    @GetMapping("/greetings")
    public List<Greeting> getAllGreetings() {
        return greetings;
    }
}
