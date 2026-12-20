package com.corejava.employeepayroll.main;
import com.corejava.employeepayroll.model.*;
import java.time.LocalDate;

public class EmployeeTest {

    public static void main(String[] args) {

        Employee emp1 = new PermanentEmployee(
                101, "Arun", 25, "arun@gmail.com",
                "9876543210", "IT", "Developer",
                LocalDate.of(2024, 1, 10),
                30000, 10000, 5000, 3000, 2000
        );

        Employee emp2 = new ContractEmployee(
                102, "Priya", 28, "priya@gmail.com",
                "9876543211", "HR", "Consultant",
                LocalDate.of(2023, 5, 15),
                500, 160
        );

        Employee emp3 = new Intern(
                103, "Rahul", 21, "rahul@gmail.com",
                "9876543212", "IT", "Intern",
                LocalDate.of(2025, 6, 1),
                10000, 2000
        );

        System.out.println("Employee Salary Details");

        System.out.println(emp1.getName() + " Salary: "
                + emp1.calculateSalary());

        System.out.println(emp2.getName() + " Salary: "
                + emp2.calculateSalary());

        System.out.println(emp3.getName() + " Salary: "
                + emp3.calculateSalary());
    }
}