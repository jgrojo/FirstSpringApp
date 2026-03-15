package com.jrg.restservice;

import com.jrg.service.GsonService;

import java.util.concurrent.atomic.AtomicLong;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
public class FirstRestService {
    private static final String template = "Greetings, %s!";
    private final AtomicLong counter = new AtomicLong();
    Logger logger = LoggerFactory.getLogger(FirstRestService.class);
    GsonService gsonService = new GsonService();

    @GetMapping("/greeting")
    public Greeting greeting(@RequestParam(defaultValue = "World") String name){
        logger.info("New inbound request...");
        return new Greeting(counter.incrementAndGet(), template.formatted(name));
    }

    @GetMapping("/returnJson")
    public String returnJson(String content) {
        return gsonService.returnJson(content);
    }
}