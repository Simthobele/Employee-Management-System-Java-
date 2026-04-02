/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.employeetest;

/**
 *
 * @author peter
 */
public class EmployeeTest {
    public static void main(String[] args) {
        // Create two Employee objects
        Employee emp1 = new Employee("John", "Doe", 12345, 3000.00);
        Employee emp2 = new Employee("Jane", "Smith", 67890, 4000.00);

        // Display employee details before raise
        System.out.println("Employee 1 Details:");
        displayEmployeeDetails(emp1);
        
        System.out.println("\nEmployee 2 Details:");
        displayEmployeeDetails(emp2);

        // Give each employee a 10% raise
        emp1.setMonthlySalary(emp1.getMonthlySalary() * 1.10);
        emp2.setMonthlySalary(emp2.getMonthlySalary() * 1.10);

        // Display employee details after raise
        System.out.println("\nEmployee 1 Details After Raise:");
        displayEmployeeDetails(emp1);
        
        System.out.println("\nEmployee 2 Details After Raise:");
        displayEmployeeDetails(emp2);
    }

    // Method to display employee details
    public static void displayEmployeeDetails(Employee emp) {
        System.out.println("First Name: " + emp.getFirstName());
        System.out.println("Last Name: " + emp.getLastName());
        System.out.println("Employee ID: " + emp.getEmployeeID());
        System.out.printf("Yearly Salary: $%.2f%n", emp.getYearlySalary());
    }
}
