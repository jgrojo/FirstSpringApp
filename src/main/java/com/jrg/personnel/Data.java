package com.jrg.personnel;

import java.util.ArrayList;
import java.util.List;

public class Data {
    private List<Employee> employees;

    public Data(){
        this.employees = new ArrayList<>();
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void setEmployees(List<Employee> employees) {
        this.employees = employees;
    }
}
