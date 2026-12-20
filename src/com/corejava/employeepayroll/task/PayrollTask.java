package com.corejava.employeepayroll.task;

import com.corejava.employeepayroll.model.Employee;
import com.corejava.employeepayroll.model.PayrollResult;
import com.corejava.employeepayroll.model.PayrollStatus;

import java.time.LocalDate;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;

public class PayrollTask implements Callable<PayrollResult> {
    private ConcurrentHashMap<Integer, PayrollResult> payrollResults;

    private Employee employee;

    public PayrollTask(Employee employee,
                       ConcurrentHashMap<Integer, PayrollResult> payrollResults) {

        this.employee = employee;
        this.payrollResults = payrollResults;

    }

    @Override
    public PayrollResult call() throws Exception {

        PayrollStatus status = PayrollStatus.PROCESSING;

        double salary = employee.calculateSalary();

        PayrollResult result = new PayrollResult(
                employee.getEmployeeId(),
                employee.getName(),
                salary,
                LocalDate.now(),
                PayrollStatus.COMPLETED
        ); payrollResults.put(employee.getEmployeeId(), result);

        return result;
    }
}
