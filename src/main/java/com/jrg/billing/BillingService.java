package com.jrg.billing;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.jrg.personnel.Data;
import com.jrg.personnel.Employee;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.google.gson.Gson;

import java.util.List;

@RestController
public class BillingService {

    @GetMapping("/billing")
    public String BillingRequest() {
        return "This is a billing service test";
    }

    @GetMapping(value = "/toJson")
    public void processJson(HttpServletRequest req, @RequestBody String data){
        Gson gson = new Gson();
        Employee jesus = new Employee();
        Data employees = gson.fromJson(data, Data.class);
        List<Employee> people = employees.getEmployees();
        System.out.printf("Request author: %s%n", req.getHeader("author"));
        for(Employee emp : people) {
            System.out.println(emp.toString());
        }
    }
}
