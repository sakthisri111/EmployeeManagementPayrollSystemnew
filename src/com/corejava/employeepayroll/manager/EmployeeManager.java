package com.corejava.employeepayroll.manager;

import com.corejava.employeepayroll.model.Employee;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EmployeeManager {

    private List<Employee> employees;
    private Map<Integer, Employee> employeeMap;

    public EmployeeManager() {
        employees = new ArrayList<>();
        employeeMap = new HashMap<>();
    }
    public void addEmployee(Employee employee) {

        // Check whether employee ID already exists
        if (employeeMap.containsKey(employee.getEmployeeId())) {
            System.out.println("Employee ID already exists!");
            return;
        }

        // Add employee to ArrayList
        employees.add(employee);

        // Add employee to HashMap
        employeeMap.put(employee.getEmployeeId(), employee);

        System.out.println("Employee added successfully!");
    }
    public void viewAllEmployees() {

        if (employees.isEmpty()) {
            System.out.println("No employees found!");
            return;
        }

        System.out.println("\n===== Employee Details =====");

        for (Employee employee : employees) {

            System.out.println("Employee ID: " + employee.getEmployeeId());
            System.out.println("Name: " + employee.getName());
            System.out.println("Age: " + employee.getAge());
            System.out.println("Email: " + employee.getEmail());
            System.out.println("Contact: " + employee.getContactNumber());
            System.out.println("Department: " + employee.getDepartment());
            System.out.println("Designation: " + employee.getDesignation());
            System.out.println("Joining Date: " + employee.getJoiningDate());
            System.out.println("Active: " + employee.isActive());
            System.out.println("Skills: " + employee.getSkills());
            System.out.println("Salary: " + employee.calculateSalary());

            System.out.println("----------------------------");
        }}
        public void searchEmployeeById(int employeeId) {

            Employee employee = employeeMap.get(employeeId);

            if (employee == null) {
                System.out.println("Employee not found!");
                return;
            }

            System.out.println("\n===== Employee Found =====");

            System.out.println("Employee ID: " + employee.getEmployeeId());
            System.out.println("Name: " + employee.getName());
            System.out.println("Age: " + employee.getAge());
            System.out.println("Email: " + employee.getEmail());
            System.out.println("Contact: " + employee.getContactNumber());
            System.out.println("Department: " + employee.getDepartment());
            System.out.println("Designation: " + employee.getDesignation());
            System.out.println("Joining Date: " + employee.getJoiningDate());
            System.out.println("Active: " + employee.isActive());
            System.out.println("Skills: " + employee.getSkills());
            System.out.println("Salary: " + employee.calculateSalary());
        }
        public void updateEmployee(int employeeId, String name,
                String email, String department,
                String designation) {

            Employee employee = employeeMap.get(employeeId);

            if (employee == null) {
                System.out.println("Employee not found!");
                return;
            }

            employee.setName(name);
            employee.setEmail(email);
            employee.setDepartment(department);
            employee.setDesignation(designation);

            System.out.println("Employee details updated successfully!");
        }
    public void removeEmployee(int employeeId) {

        Employee employee = employeeMap.get(employeeId);

        if (employee == null) {
            System.out.println("Employee not found!");
            return;
        }

        // Remove from ArrayList
        employees.remove(employee);

        // Remove from HashMap
        employeeMap.remove(employeeId);

        System.out.println("Employee removed successfully!");
    }
    public void deactivateEmployee(int employeeId) {

        Employee employee = employeeMap.get(employeeId);

        if (employee == null) {
            System.out.println("Employee not found!");
            return;
        }

        employee.setActive(false);

        System.out.println("Employee deactivated successfully!");
    }
    public void activateEmployee(int employeeId) {

        Employee employee = employeeMap.get(employeeId);

        if (employee == null) {
            System.out.println("Employee not found!");
            return;
        }

        employee.setActive(true);

        System.out.println("Employee activated successfully!");
    }
    public void addSkillToEmployee(int employeeId, String skill) {

        Employee employee = employeeMap.get(employeeId);

        if (employee == null) {
            System.out.println("Employee not found!");
            return;
        }

        boolean added = employee.getSkills().add(skill);

        if (added) {
            System.out.println("Skill added successfully!");
        } else {
            System.out.println("Skill already exists!");
        }
    }public void removeSkillFromEmployee(int employeeId, String skill) {

        Employee employee = employeeMap.get(employeeId);

        if (employee == null) {
            System.out.println("Employee not found!");
            return;
        }

        boolean removed = employee.getSkills().remove(skill);

        if (removed) {
            System.out.println("Skill removed successfully!");
        } else {
            System.out.println("Skill not found!");
        }
    }public void displayEmployeeSkills(int employeeId) {

        Employee employee = employeeMap.get(employeeId);

        if (employee == null) {
            System.out.println("Employee not found!");
            return;
        }

        System.out.println("Skills of " + employee.getName() + ":");

        for (String skill : employee.getSkills()) {
            System.out.println(skill);
        }
    }
    public void generateEmployeeReport() {

        if (employees.isEmpty()) {
            System.out.println("No employee records available.");
            return;
        }

        int activeCount = 0;
        int inactiveCount = 0;

        double totalSalary = 0;
        double highestSalary = Double.NEGATIVE_INFINITY;
        double lowestSalary = Double.MAX_VALUE;

        Employee highestPaid = null;
        Employee lowestPaid = null;

        Map<String, Integer> departmentCount = new HashMap<>();

        for (Employee employee : employees) {

            double salary = employee.calculateSalary();

            totalSalary += salary;

            if (employee.isActive()) {
                activeCount++;
            } else {
                inactiveCount++;
            }

            if (salary > highestSalary) {
                highestSalary = salary;
                highestPaid = employee;
            }

            if (salary < lowestSalary) {
                lowestSalary = salary;
                lowestPaid = employee;
            }

            departmentCount.put(
                    employee.getDepartment(),
                    departmentCount.getOrDefault(employee.getDepartment(), 0) + 1
            );
        }

        System.out.println("\n========== EMPLOYEE REPORT ==========");
        System.out.println("Total Employees: " + employees.size());
        System.out.println("Active Employees: " + activeCount);
        System.out.println("Inactive Employees: " + inactiveCount);
        System.out.println("Total Salary Expenditure: " + totalSalary);

        System.out.println("\nHighest Paid Employee: "
                + highestPaid.getName() + " - " + highestSalary);

        System.out.println("Lowest Paid Employee: "
                + lowestPaid.getName() + " - " + lowestSalary);

        System.out.println("\nDepartment-wise Employee Count:");

        for (Map.Entry<String, Integer> entry : departmentCount.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
    public Employee getEmployeeById(int employeeId) {
        return employeeMap.get(employeeId);
    }
    }


