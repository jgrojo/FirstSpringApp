package com.jrg.personnel;

public class Employee {

    private String firstName;
    private String lastName;

    public Employee(){
        this.firstName = "";
        this.lastName = "";
    }

    public void setNames(String name, String lastName){
        this.firstName = name;
        this.lastName = lastName;
    }

    public String getFirstName(){
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String toString(){
        return "First Name: %s and Last Name: %s".formatted(firstName,lastName);
    }
}
