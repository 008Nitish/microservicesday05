package com.example.demo.controller;
//
//public class ICICIRestController {
//
//}

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.consumer.ICICIRestConsumer;

@RestController
@RequestMapping("/icici")
public class ICICIRestController {

    private final ICICIRestConsumer consumer;

    public ICICIRestController(ICICIRestConsumer consumer) {
        this.consumer = consumer;
    }

    @GetMapping("/pay")
    public String payment() {
        return consumer.getPayment();
    }
}