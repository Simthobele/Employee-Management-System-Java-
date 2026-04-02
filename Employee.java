/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.employeetest;

/**
 *
 * @author peter
 */
public class Employee {
    // Private instance variables
    private String firstName;
    private String lastName;
    private int employeeID;
    private double monthlySalary;

    // Constructor to initialize the instance variables
    public Employee(String firstName, String lastName, int employeeID, double monthlySalary) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.employeeID = employeeID;
        setMonthlySalary(monthlySalary); // Use the setter to ensure salary is valid
    }

    // Set method for firstName
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    // Get method for firstName
    public String getFirstName() {
        return firstName;
    }

    // Set method for lastName
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    // Get method for lastName
    public String getLastName() {
        return lastName;
    }

    // Set method for employeeID
    public void setEmployeeID(int employeeID) {
        this.employeeID = employeeID;
    }

    // Get method for employeeID
    public int getEmployeeID() {
        return employeeID;
    }

    // Set method for monthlySalary
    public void setMonthlySalary(double monthlySalary) {
        this.monthlySalary = (monthlySalary > 0) ? monthlySalary : 0; // Set to zero if negative
    }

    // Get method for monthlySalary
    public double getMonthlySalary() {
        return monthlySalary;
    }

    // Method to calculate yearly salary
    public double getYearlySalary() {
        return monthlySalary * 12;
    }
}
