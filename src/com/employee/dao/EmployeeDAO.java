package com.employee.dao;

import com.employee.model.Employee;

import java.util.List;

public interface EmployeeDAO {

    //add employee
    public boolean addEmployee(Employee emp);

    //get all employees
    public List<Employee> getAllEmployees();

    //get single employee by id
    public Employee getEmployeeById(int empId);

    //search employees by name
    public List<Employee> getEmployeesByName(String empName);

    //update employee
    public boolean updateEmployee(Employee emp);

    //delete employee
    public boolean deleteEmployee(int empId);
}
