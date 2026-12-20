package com.corejava.employeepayroll.model;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public abstract class Employee {
    private int employeeId;
    private String name;
    private int age;
    private String email;
    private String contactNumber;
    private String department;
    private String designation;
    private LocalDate joiningDate;
    private Set<String> skills;
    private boolean active;

    // Constructor
    public Employee(int employeeId, String name, int age,
                    String email, String contactNumber,
                    String department, String designation,
                    LocalDate joiningDate) {

        this.employeeId = employeeId;
        this.name = name;
        this.age = age;
        this.email = email;
        this.contactNumber = contactNumber;
        this.department = department;
        this.designation = designation;
        this.joiningDate = joiningDate;

        this.skills = new HashSet<>();
        this.active = true;
    }

    // Abstract method
    public abstract double calculateSalary();

    // Add employee skill
    public void addSkill(String skill) {
        skills.add(skill);
    }

    // Remove employee skill
    public void removeSkill(String skill) {
        skills.remove(skill);
    }

    // Getters

    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getEmail() {
        return email;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public String getDepartment() {
        return department;
    }

    public String getDesignation() {
        return designation;
    }

    public LocalDate getJoiningDate() {
        return joiningDate;
    }

    public Set<String> getSkills() {
        return skills;
    }

    public boolean isActive() {
        return active;
    }

    // Setters

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
