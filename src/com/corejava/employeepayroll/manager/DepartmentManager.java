package com.corejava.employeepayroll.manager;

import com.corejava.employeepayroll.model.Department;
import com.corejava.employeepayroll.model.Employee;

import java.util.HashMap;
import java.util.Map;

public class DepartmentManager {

    private Map<Integer, Department> departments;

    // Constructor
    public DepartmentManager() {
        departments = new HashMap<>();
    }
    public void addDepartment(Department department) {

        int departmentId = department.getDepartmentId();

        if (departments.containsKey(departmentId)) {
            System.out.println("Department ID already exists!");
            return;
        }

        departments.put(departmentId, department);

        System.out.println("Department added successfully!");
    }
    public Department getDepartmentById(int departmentId) {

        Department department = departments.get(departmentId);

        if (department == null) {
            System.out.println("Department not found!");
            return null;
        }

        return department;
    }
    public void displayAllDepartments() {

        if (departments.isEmpty()) {
            System.out.println("No departments found!");
            return;
        }

        System.out.println("\n===== Department Details =====");

        for (Map.Entry<Integer, Department> entry : departments.entrySet()) {

            Department department = entry.getValue();

            System.out.println("Department ID: " + entry.getKey());

            System.out.println("Department Name: "
                    + department.getDepartmentName());

            System.out.println("Number of Employees: "
                    + department.getEmployees().size());

            System.out.println("-----------------------------");
        }
    }
    public void assignEmployeeToDepartment(
            Employee employee, int departmentId) {

        Department department = departments.get(departmentId);

        if (department == null) {
            System.out.println("Department not found!");
            return;
        }

        if (employee == null) {
            System.out.println("Employee not found!");
            return;
        }

        department.addEmployee(employee);

        employee.setDepartment(department.getDepartmentName());

        System.out.println("Employee assigned successfully!");
    }
}
