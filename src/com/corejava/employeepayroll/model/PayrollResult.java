package com.corejava.employeepayroll.model;
import java.time.LocalDate;

public class PayrollResult {

    private int employeeId;
    private String employeeName;
    private double salary;
    private LocalDate payrollDate;
    private PayrollStatus status;

    public PayrollResult(int employeeId, String employeeName,
                         double salary, LocalDate payrollDate,
                         PayrollStatus status) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.salary = salary;
        this.payrollDate = payrollDate;
        this.status = status;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public double getSalary() {
        return salary;
    }

    public LocalDate getPayrollDate() {
        return payrollDate;
    }

    public PayrollStatus getStatus() {
        return status;
    }

    public void setStatus(PayrollStatus status) {
        this.status = status;
    }

    public void displayPayrollResult() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Salary: " + salary);
        System.out.println("Payroll Date: " + payrollDate);
        System.out.println("Status: " + status);
    }
}
