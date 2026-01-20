package com.coderjd.practice.logging_spring_boot.controller;

import com.coderjd.practice.logging_spring_boot.service.GreetingsService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class GreetingController {
    private Logger logger = LoggerFactory.getLogger(GreetingController.class);

    @Autowired
    private GreetingsService greetingsService;

    @GetMapping("/hello")
    public String controlGreetings(@RequestParam(name = "name", required = false) String name) {

        logger.debug("/hello - request received - {}", name);
        String response = greetingsService.sayHello(name);
        logger.debug("responding back to /hello - response: {}", response);
        return response;
    }
}
