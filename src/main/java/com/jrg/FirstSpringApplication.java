package com.jrg;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.jrg.billing.InvoiceHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import tools.jackson.databind.ObjectMapper;

@RestController
@SpringBootApplication
public class FirstSpringApplication {

    Logger logger = LoggerFactory.getLogger(FirstSpringApplication.class);

    @GetMapping("/")
    String home() {
        String json;
        InvoiceHandler invHandler = new InvoiceHandler();
        invHandler.setCountry("MX");
        invHandler.setInvoiceId("ENG124554");
        invHandler.setInvoiceStatus("Processed");
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        json = gson.toJson(invHandler);
        System.out.printf("Json from invHandler: %s%n", json);
        return "Hello World";
    }

    public static void main(String[] args) {
        LoggerFactory.getLogger(FirstSpringApplication.class).info("Starting FirstSpringApplication()");
        SpringApplication.run(FirstSpringApplication.class, args);
    }
}