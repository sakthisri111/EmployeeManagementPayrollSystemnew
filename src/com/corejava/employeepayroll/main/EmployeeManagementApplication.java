package com.corejava.employeepayroll.main;

import com.corejava.employeepayroll.manager.EmployeeManager;
import com.corejava.employeepayroll.manager.DepartmentManager;
import com.corejava.employeepayroll.manager.PayrollManager;

import java.util.Scanner;

import com.corejava.employeepayroll.model.Employee;
import com.corejava.employeepayroll.model.PermanentEmployee;
import com.corejava.employeepayroll.model.ContractEmployee;
import com.corejava.employeepayroll.model.Intern;

import java.time.LocalDate;
import com.corejava.employeepayroll.model.Department;



public class EmployeeManagementApplication {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        EmployeeManager employeeManager = new EmployeeManager();
        DepartmentManager departmentManager = new DepartmentManager();
        PayrollManager payrollManager = new PayrollManager();

        int choice;

        do {
            System.out.println("\n========== EMPLOYEE MANAGEMENT & PAYROLL SYSTEM ==========");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Remove Employee");
            System.out.println("6. Activate Employee");
            System.out.println("7. Deactivate Employee");
            System.out.println("8. Manage Employee Skills");
            System.out.println("9. Generate Employee Report");
            System.out.println("10. Department Management");
            System.out.println("11. Payroll Management");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {

//                case 1:
//                    System.out.println("Add Employee selected.");
//                    break;
                   case 1:
                    addEmployee(scanner, employeeManager);
                    break;

                case 2:
                    employeeManager.viewAllEmployees();
                    break;

//                case 3:
//                    System.out.println("Search Employee selected.");
//                    break;
                case 3:
                    searchEmployee(scanner, employeeManager);
                    break;

//                case 4:
//                    System.out.println("Update Employee selected.");
//                    break;

                case 4:
                    updateEmployee(scanner, employeeManager);
                    break;
//                case 5:
//                    System.out.println("Remove Employee selected.");
//                    break;
                case 5:
                    removeEmployee(scanner, employeeManager);
                    break;

//                case 6:
//                    System.out.println("Activate Employee selected.");
//                    break;
                case 6:
                    activateEmployee(scanner, employeeManager);
                    break;

//                case 7:
//                    System.out.println("Deactivate Employee selected.");
//                    break;
                case 7:
                    deactivateEmployee(scanner, employeeManager);
                    break;

//                case 8:
//                    System.out.println("Manage Skills selected.");
//                    break;
                case 8:
                    manageSkills(scanner, employeeManager);
                    break;

                case 9:
                    employeeManager.generateEmployeeReport();
                    break;

//                case 10:
//                    System.out.println("Department Management selected.");
//                    break;
                case 10:
                    manageDepartments(scanner, departmentManager, employeeManager);
                    break;

//                case 11:
//                    System.out.println("Payroll Management selected.");
//                    break;
                case 11:
                    managePayroll(scanner, employeeManager, payrollManager);
                    break;

                case 0:
                    System.out.println("Exiting Employee Management System...");
                    payrollManager.shutdownExecutor();
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 0);

        scanner.close();
    }
    public static void addEmployee(Scanner scanner,
                                   EmployeeManager employeeManager) {

        System.out.println("\n===== ADD EMPLOYEE =====");

        System.out.print("Enter Employee ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        System.out.print("Enter Contact Number: ");
        String contact = scanner.nextLine();

        System.out.print("Enter Department: ");
        String department = scanner.nextLine();

        System.out.print("Enter Designation: ");
        String designation = scanner.nextLine();

        System.out.print("Enter Joining Date (yyyy-mm-dd): ");
        LocalDate joiningDate = LocalDate.parse(scanner.nextLine());

        System.out.println("\nSelect Employee Type:");
        System.out.println("1. Permanent Employee");
        System.out.println("2. Contract Employee");
        System.out.println("3. Intern");

        System.out.print("Enter choice: ");
        int type = scanner.nextInt();

        switch (type) {

            case 1:
                System.out.print("Enter Basic Salary: ");
                double basic = scanner.nextDouble();

                System.out.print("Enter HRA: ");
                double hra = scanner.nextDouble();

                System.out.print("Enter DA: ");
                double da = scanner.nextDouble();

                System.out.print("Enter Allowances: ");
                double allowances = scanner.nextDouble();

                System.out.print("Enter Deductions: ");
                double deductions = scanner.nextDouble();

                employeeManager.addEmployee(
                        new PermanentEmployee(id, name, age, email,
                                contact, department, designation,
                                joiningDate, basic, hra, da,
                                allowances, deductions)
                );
                break;

            case 2:
                System.out.print("Enter Hourly Rate: ");
                double rate = scanner.nextDouble();

                System.out.print("Enter Hours Worked: ");
                int hours = scanner.nextInt();

                employeeManager.addEmployee(
                        new ContractEmployee(id, name, age, email,
                                contact, department, designation,
                                joiningDate, rate, hours)
                );
                break;

            case 3:
                System.out.print("Enter Stipend: ");
                double stipend = scanner.nextDouble();

                System.out.print("Enter Allowance: ");
                double allowance = scanner.nextDouble();

                employeeManager.addEmployee(
                        new Intern(id, name, age, email,
                                contact, department, designation,
                                joiningDate, stipend, allowance)
                );
                break;

            default:
                System.out.println("Invalid employee type!");
        }

        scanner.nextLine();
    }
    public static void searchEmployee(Scanner scanner,
                                      EmployeeManager employeeManager) {

        System.out.println("\n===== SEARCH EMPLOYEE =====");

        System.out.print("Enter Employee ID: ");
        int id = scanner.nextInt();

        employeeManager.searchEmployeeById(id);
    }
    public static void updateEmployee(Scanner scanner,
                                      EmployeeManager employeeManager) {

        System.out.println("\n===== UPDATE EMPLOYEE =====");

        System.out.print("Enter Employee ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter New Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter New Email: ");
        String email = scanner.nextLine();

        System.out.print("Enter New Department: ");
        String department = scanner.nextLine();

        System.out.print("Enter New Designation: ");
        String designation = scanner.nextLine();

        employeeManager.updateEmployee(
                id, name, email, department, designation
        );
    }
    public static void removeEmployee(Scanner scanner,
                                      EmployeeManager employeeManager) {

        System.out.println("\n===== REMOVE EMPLOYEE =====");

        System.out.print("Enter Employee ID: ");
        int id = scanner.nextInt();

        employeeManager.removeEmployee(id);
    }
    public static void activateEmployee(Scanner scanner,
                                        EmployeeManager employeeManager) {

        System.out.print("Enter Employee ID to activate: ");
        int id = scanner.nextInt();

        employeeManager.activateEmployee(id);
    }

    public static void deactivateEmployee(Scanner scanner,
                                          EmployeeManager employeeManager) {

        System.out.print("Enter Employee ID to deactivate: ");
        int id = scanner.nextInt();

        employeeManager.deactivateEmployee(id);
    }
    public static void manageSkills(Scanner scanner,
                                    EmployeeManager employeeManager) {

        System.out.println("\n===== MANAGE EMPLOYEE SKILLS =====");
        System.out.println("1. Add Skill");
        System.out.println("2. Remove Skill");
        System.out.println("3. Display Skills");

        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Employee ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {

            case 1:
                System.out.print("Enter Skill: ");
                String skillToAdd = scanner.nextLine();

                employeeManager.addSkillToEmployee(id, skillToAdd);
                break;

            case 2:
                System.out.print("Enter Skill to Remove: ");
                String skillToRemove = scanner.nextLine();

                employeeManager.removeSkillFromEmployee(id, skillToRemove);
                break;

            case 3:
                employeeManager.displayEmployeeSkills(id);
                break;

            default:
                System.out.println("Invalid choice!");
        }
    }
    public static void manageDepartments(
            Scanner scanner,
            DepartmentManager departmentManager,
            EmployeeManager employeeManager) {

        System.out.println("\n===== DEPARTMENT MANAGEMENT =====");
        System.out.println("1. Add Department");
        System.out.println("2. View All Departments");
        System.out.println("3. Assign Employee to Department");

        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {

            case 1:
                System.out.print("Enter Department ID: ");
                int departmentId = scanner.nextInt();
                scanner.nextLine();

                System.out.print("Enter Department Name: ");
                String departmentName = scanner.nextLine();

                departmentManager.addDepartment(
                        new Department(departmentId, departmentName)
                );
                break;

            case 2:
                departmentManager.displayAllDepartments();
                break;

            case 3:
                System.out.print("Enter Employee ID: ");
                int employeeId = scanner.nextInt();

                System.out.print("Enter Department ID: ");
                int deptId = scanner.nextInt();

                Employee employee =
                        employeeManager.getEmployeeById(employeeId);

                departmentManager.assignEmployeeToDepartment(
                        employee, deptId
                );
                break;

            default:
                System.out.println("Invalid choice!");
        }
    }
    public static void managePayroll(Scanner scanner,
                                     EmployeeManager employeeManager,
                                     PayrollManager payrollManager) {

        int choice;

        do {
            System.out.println("\n===== PAYROLL MANAGEMENT =====");
            System.out.println("1. Process Individual Payroll");
            System.out.println("2. Add Employee to Payroll Queue");
            System.out.println("3. Process Next Payroll");
            System.out.println("4. View Next Employee in Queue");
            System.out.println("5. Process Bulk Payroll");
            System.out.println("6. View Payroll History");
            System.out.println("7. Search Payroll by Employee ID");
            System.out.println("8. View Concurrent Payroll Results");
            System.out.println("0. Back to Main Menu");

            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = scanner.nextInt();

                    Employee employee = employeeManager.getEmployeeById(id);

                    if (employee != null) {
                        payrollManager.processPayroll(employee);
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;

                case 2:
                    System.out.print("Enter Employee ID: ");
                    int queueId = scanner.nextInt();

                    Employee queueEmployee =
                            employeeManager.getEmployeeById(queueId);

                    if (queueEmployee != null) {
                        payrollManager.addToPayrollQueue(queueEmployee);
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;

                case 3:
                    payrollManager.processNextPayroll();
                    break;

                case 4:
                    payrollManager.viewNextPayroll();
                    break;

                case 5:
                    payrollManager.processBulkPayroll();
                    break;

                case 6:
                    payrollManager.viewAllPayrollHistory();
                    break;

                case 7:
                    System.out.print("Enter Employee ID: ");
                    int searchId = scanner.nextInt();

                    payrollManager.viewPayrollByEmployeeId(searchId);
                    break;

                case 8:
                    payrollManager.viewConcurrentPayrollResults();
                    break;

                case 0:
                    System.out.println("Returning to Main Menu.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 0);
    }

}