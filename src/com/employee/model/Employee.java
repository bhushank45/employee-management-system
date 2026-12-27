package com.employee.model;

import java.math.BigDecimal;
import java.sql.Date;

public class Employee {
    private int empId;
    private String empName;
    private String email;
    private String phone;
    private String department;
    private String designation;
    private BigDecimal salary;
    private Date joiningDate;


    public Employee() {
    }

    public Employee(int empId, String empName, String email, String phone, String department,
                    String designation, BigDecimal salary, Date joiningDate) {
        this.empId = empId;
        this.empName = empName;
        this.email = email;
        this.phone = phone;
        this.department = department;
        this.designation = designation;
        this.salary = salary;
        this.joiningDate = joiningDate;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }

    public Date getJoiningDate() {
        return joiningDate;
    }

    public void setJoiningDate(Date joiningDate) {
        this.joiningDate = joiningDate;
    }

    @Override
    public String toString() {
        return "Employee [" +
                "ID=" + empId +
                ", Name=" + empName +
                ", Email=" + email +
                ", Phone=" + phone +
                ", Dept=" + department +
                ", Designation=" + designation +
                ", Salary=" + salary +
                ", JoiningDate=" + joiningDate +
                "]";
    }
}
