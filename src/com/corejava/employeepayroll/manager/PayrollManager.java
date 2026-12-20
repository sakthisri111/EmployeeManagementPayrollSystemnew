package com.corejava.employeepayroll.manager;

import com.corejava.employeepayroll.model.Employee;
import com.corejava.employeepayroll.model.PayrollResult;
import com.corejava.employeepayroll.model.PayrollStatus;
import com.corejava.employeepayroll.task.PayrollTask;

import java.time.LocalDate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ExecutionException;

public class PayrollManager {
    private List<Employee> employees;
    private Map<Integer, Employee> employeeMap;
    public void generateEmployeeReport() {

        if (employees.isEmpty()) {
            System.out.println("No employee records available.");
            return;
        }

        int activeCount = 0;
        int inactiveCount = 0;

        double totalSalary = 0;
        double highestSalary = Double.MIN_VALUE;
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
    // Payroll history
    private List<PayrollResult> payrollHistory;

    // Latest payroll record for each employee
    private Map<Integer, PayrollResult> payrollMap;

    // Employees waiting for payroll processing
    private Queue<Employee> payrollQueue;

    // Thread pool
    private ExecutorService executor;

    // Thread-safe payroll result storage
    private ConcurrentHashMap<Integer, PayrollResult> concurrentPayrollResults;


    // Constructor
    public PayrollManager() {

        payrollHistory = new ArrayList<>();

        payrollMap = new HashMap<>();

        payrollQueue = new ArrayDeque<>();

        executor = Executors.newFixedThreadPool(3);

        concurrentPayrollResults = new ConcurrentHashMap<>();
    }


    // Process payroll for one employee
    public PayrollResult processPayroll(Employee employee) {

        if (employee == null) {
            System.out.println("Employee cannot be null.");
            return null;
        }

        if (!employee.isActive()) {
            System.out.println("Inactive employee cannot be processed.");
            return null;
        }

        PayrollStatus status = PayrollStatus.PROCESSING;

        double salary = employee.calculateSalary();

        PayrollResult result = new PayrollResult(
                employee.getEmployeeId(),
                employee.getName(),
                salary,
                LocalDate.now(),
                status
        );

        result.setStatus(PayrollStatus.COMPLETED);

        payrollHistory.add(result);

        payrollMap.put(employee.getEmployeeId(), result);

        System.out.println("Payroll processed successfully!");

        return result;
    }


    // View latest payroll record by employee ID
    public void viewPayrollByEmployeeId(int employeeId) {

        PayrollResult result = payrollMap.get(employeeId);

        if (result == null) {
            System.out.println("No payroll record found for employee ID: " + employeeId);
            return;
        }

        result.displayPayrollResult();
    }


    // View complete payroll history
    public void viewAllPayrollHistory() {

        if (payrollHistory.isEmpty()) {
            System.out.println("No payroll records available.");
            return;
        }

        for (PayrollResult result : payrollHistory) {

            System.out.println("-------------------------");

            result.displayPayrollResult();
        }
    }


    // Add employee to payroll queue
    public void addToPayrollQueue(Employee employee) {

        if (employee == null) {
            System.out.println("Employee cannot be null.");
            return;
        }

        if (!employee.isActive()) {
            System.out.println("Inactive employee cannot be added to payroll queue.");
            return;
        }

        payrollQueue.offer(employee);

        System.out.println(employee.getName() + " added to payroll queue.");
    }


    // Process next employee from queue
    public void processNextPayroll() {

        Employee employee = payrollQueue.poll();

        if (employee == null) {
            System.out.println("Payroll queue is empty.");
            return;
        }

        System.out.println("Processing payroll for: " + employee.getName());

        processPayroll(employee);
    }


    // View next employee without removing from queue
    public void viewNextPayroll() {

        Employee employee = payrollQueue.peek();

        if (employee == null) {
            System.out.println("Payroll queue is empty.");
            return;
        }

        System.out.println("Next employee in payroll queue: "
                + employee.getName());
    }


    // Bulk payroll processing using multithreading
    public void processBulkPayroll() {

        List<Future<PayrollResult>> futures = new ArrayList<>();

        while (!payrollQueue.isEmpty()) {

            Employee employee = payrollQueue.poll();

            PayrollTask task = new PayrollTask(
                    employee,
                    concurrentPayrollResults
            );

            Future<PayrollResult> future = executor.submit(task);

            futures.add(future);
        }

        for (Future<PayrollResult> future : futures) {

            try {

                PayrollResult result = future.get();

                payrollHistory.add(result);

                payrollMap.put(result.getEmployeeId(), result);

                System.out.println("Payroll completed for: "
                        + result.getEmployeeName());

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();

                System.out.println("Payroll processing was interrupted.");

                break;

            } catch (ExecutionException e) {

                System.out.println("Payroll processing failed: "
                        + e.getCause().getMessage());
            }
        }
    }


    // Shut down ExecutorService
    public void shutdownExecutor() {

        executor.shutdown();

        System.out.println("Payroll ExecutorService shut down.");
    }
    public void viewConcurrentPayrollResults() {

        if (concurrentPayrollResults.isEmpty()) {
            System.out.println("No concurrent payroll results available.");
            return;
        }

        for (Map.Entry<Integer, PayrollResult> entry :
                concurrentPayrollResults.entrySet()) {

            System.out.println("-------------------------");
            System.out.println("Employee ID: " + entry.getKey());

            entry.getValue().displayPayrollResult();
        }
    }
}