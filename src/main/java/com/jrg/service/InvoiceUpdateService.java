package com.jrg.service;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InvoiceUpdateService {

    @PostMapping(value = "/update-service", produces = "application/json")
    public ResponseEntity<String> UpdateInvoice(HttpServletRequest req, @RequestBody String jsonString) {
        if(jsonString == null || jsonString.isEmpty()) {
            return new ResponseEntity<String>("Request body cannot be null.", HttpStatus.NOT_ACCEPTABLE);
        }

        return new ResponseEntity<String>("Successful UpdateInvoice run.",HttpStatus.OK);
    }
}
