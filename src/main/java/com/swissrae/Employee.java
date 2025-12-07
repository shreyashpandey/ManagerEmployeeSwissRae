package com.swissrae;

public class Employee {
    public String id;
    public String firstName;
    public String lastName;
    public double salary;
    public String managerId;

    public String fullName() {
        return firstName + " " + lastName;
    }
}
