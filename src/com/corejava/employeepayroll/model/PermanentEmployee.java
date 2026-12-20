package com.corejava.employeepayroll.model;
import java.time.LocalDate;

public class PermanentEmployee extends Employee {

    private double basicSalary;
    private double hra;
    private double da;
    private double allowances;
    private double deductions;

    public PermanentEmployee(int employeeId, String name, int age,
                             String email, String contactNumber,
                             String department, String designation,
                             LocalDate joiningDate,
                             double basicSalary, double hra,
                             double da, double allowances,
                             double deductions) {

        super(employeeId, name, age, email, contactNumber,
                department, designation, joiningDate);

        this.basicSalary = basicSalary;
        this.hra = hra;
        this.da = da;
        this.allowances = allowances;
        this.deductions = deductions;
    }

    @Override
    public double calculateSalary() {

        return basicSalary + hra + da + allowances - deductions;
    }
}
