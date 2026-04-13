package com.example.junitAndMokitoExample1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @GetMapping("/HelloWorld")
    public String helloWorld() {
        return "Hello World";
    }
}
