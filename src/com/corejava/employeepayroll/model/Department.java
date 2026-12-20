package com.corejava.employeepayroll.model;

import java.util.ArrayList;
import java.util.List;

public class Department {

    private int departmentId;
    private String departmentName;
    private List<Employee> employees;

    // Constructor
    public Department(int departmentId, String departmentName) {

        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.employees = new ArrayList<>();
    }

    // Add employee to department
    public void addEmployee(Employee employee) {

        employees.add(employee);

        System.out.println("Employee added to department successfully!");
    }

    // Remove employee from department
    public void removeEmployee(Employee employee) {

        employees.remove(employee);
    }

    // Display department employees
    public void displayEmployees() {

        if (employees.isEmpty()) {
            System.out.println("No employees in this department!");
            return;
        }

        for (Employee employee : employees) {

            System.out.println("Employee ID: " + employee.getEmployeeId());
            System.out.println("Employee Name: " + employee.getName());
            System.out.println("----------------------");
        }
    }

    // Getters

    public int getDepartmentId() {
        return departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public List<Employee> getEmployees() {
        return employees;
    }
}
