package com.employee.dao_impl;

import com.employee.config.DBConnection;
import com.employee.dao.EmployeeDAO;
import com.employee.model.Employee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAOImpl implements EmployeeDAO {

    @Override
    public boolean addEmployee(Employee emp) {
        String query = "INSERT INTO employees (emp_name, email, phone, department, designation, salary) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1,emp.getEmpName());
            ps.setString(2, emp.getEmail());
            ps.setString(3, emp.getPhone());
            ps.setString(4, emp.getDepartment());
            ps.setString(5, emp.getDesignation());
            ps.setBigDecimal(6, emp.getSalary());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error adding employee: "+e.getMessage());
        }
        return false;
    }

    @Override
    public List<Employee> getAllEmployees() {
        List<Employee> empList = new ArrayList<>();
        String query = "SELECT emp_id, emp_name, email, phone, department, designation, salary, joining_date FROM  employees";

        try(Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                empList.add(new Employee(
                    rs.getInt("emp_id"),
                    rs.getString("emp_name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("department"),
                    rs.getString("designation"),
                    rs.getBigDecimal("salary"),
                    rs.getDate("joining_date")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching employees: " + e.getMessage());
        }
        return empList;
    }

    @Override
    public Employee getEmployeeById(int empId) {
        String query = "SELECT emp_id, emp_name, email, phone, department, designation, salary, joining_date FROM employees WHERE emp_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, empId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Employee(
                            rs.getInt("emp_id"),
                            rs.getString("emp_name"),
                            rs.getString("email"),
                            rs.getString("phone"),
                            rs.getString("department"),
                            rs.getString("designation"),
                            rs.getBigDecimal("salary"),
                            rs.getDate("joining_date")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Error fetching employee by ID: " + e.getMessage());
        }
        return null;
    }

    @Override
    public List<Employee> getEmployeesByName(String empName) {
        List<Employee> empList = new ArrayList<>();
        String query = "SELECT emp_id, emp_name, email, phone, department, designation, salary, joining_date FROM employees WHERE emp_name LIKE ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, "%" + empName + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    empList.add(new Employee(
                            rs.getInt("emp_id"),
                            rs.getString("emp_name"),
                            rs.getString("email"),
                            rs.getString("phone"),
                            rs.getString("department"),
                            rs.getString("designation"),
                            rs.getBigDecimal("salary"),
                            rs.getDate("joining_date")
                    ));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error searching employee by name: " + e.getMessage());
        }
        return empList;
    }

    @Override
    public boolean updateEmployee(Employee emp) {
        String query = "UPDATE employees SET emp_name = ?, email = ?, phone = ?, department = ?, designation = ?, salary = ? WHERE emp_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, emp.getEmpName());
            ps.setString(2, emp.getEmail());
            ps.setString(3, emp.getPhone());
            ps.setString(4, emp.getDepartment());
            ps.setString(5, emp.getDesignation());
            ps.setBigDecimal(6, emp.getSalary());
            ps.setInt(7, emp.getEmpId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error updating employee: " + e.getMessage());
        }
        return false;
    }

    @Override
    public boolean deleteEmployee(int empId) {
        String query = "DELETE FROM employees WHERE emp_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, empId);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error deleting employee: " + e.getMessage());
        }
        return false;
    }
}
