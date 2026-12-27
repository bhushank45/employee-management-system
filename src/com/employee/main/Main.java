package com.employee.main;

import com.employee.dao.AdminDAO;
import com.employee.dao.EmployeeDAO;
import com.employee.dao_impl.AdminDAOImpl;
import com.employee.dao_impl.EmployeeDAOImpl;
import com.employee.model.Employee;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static int readInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            sc.next();
        }

        int number = sc.nextInt();
        sc.nextLine();
        return number;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AdminDAO adminDAO = new AdminDAOImpl();
        EmployeeDAO employeeDAO = new EmployeeDAOImpl();

        System.out.println("*** Employee Management System ***");

        System.out.println("\n--- Welcome ---");
        System.out.println("1. Login");
        System.out.println("0. Exit");
        System.out.print("Enter choice: ");
        int startChoice = readInt(sc);

        if (startChoice == 0) {
            System.out.println("Goodbye!");
            sc.close();
            return;
        }

        if (startChoice != 1) {
            System.out.println("Invalid choice. Exiting...");
            sc.close();
            return;
        }

        //login
        System.out.println("\n---Admin Login---");
        System.out.print("Email: ");
        String adminEmail = sc.nextLine().trim();

        System.out.print("Password: ");
        String adminPassword = sc.nextLine().trim();

        if (!adminDAO.login(adminEmail, adminPassword)) {
            System.out.println("Invalid login. Exiting...");
            sc.close();
            return;
        }

        System.out.println("Login successful!");

        int choice;
        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. View Employee by ID");
            System.out.println("4. Search Employee by Name");
            System.out.println("5. Update Employee");
            System.out.println("6. Delete Employee");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = readInt(sc);

            switch (choice) {
                case 1 -> {
                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Email: ");
                    String email = sc.nextLine();

                    System.out.print("Phone: ");
                    String phone = sc.nextLine();

                    System.out.print("Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Designation: ");
                    String desig = sc.nextLine();

                    System.out.print("Salary: ");
                    BigDecimal salary = sc.nextBigDecimal();
                    sc.nextLine();

                    Employee emp = new Employee();
                    emp.setEmpName(name);
                    emp.setEmail(email);
                    emp.setPhone(phone);
                    emp.setDepartment(dept);
                    emp.setDesignation(desig);
                    emp.setSalary(salary);

                    if (employeeDAO.addEmployee(emp)) {
                        System.out.println("Employee added!");
                    } else {
                        System.out.println("Failed to add employee");
                    }
                }
                case 2 -> {
                    List<Employee> list = employeeDAO.getAllEmployees();
                    if (list.isEmpty()) {
                        System.out.println("No employees found");
                    } else {
                        for (Employee e : list) {
                            System.out.println(e.getEmpId() + " | " + e.getEmpName() + " | " + e.getEmail() +
                                    " | " + e.getDepartment() + " | " + e.getSalary());
                        }
                    }
                }
                case 3 -> {
                    System.out.print("Enter Employee ID: ");
                    int id = readInt(sc);
                    Employee e = employeeDAO.getEmployeeById(id);
                    if (e != null) {
                        System.out.println(e.getEmpId() + " | " + e.getEmpName() + " | " + e.getEmail() +
                                " | " + e.getDepartment() + " | " + e.getSalary());
                    } else {
                        System.out.println("Employee not found with this id "+id);
                    }
                }
                case 4 -> {
                    System.out.print("Enter Name to search: ");
                    String name = sc.nextLine();
                    List<Employee> list = employeeDAO.getEmployeesByName(name);
                    if (list.isEmpty()) {
                        System.out.println("No matching employees found");
                    } else {
                        for (Employee e : list) {
                            System.out.println(e.getEmpId() + " | " + e.getEmpName() + " | " + e.getEmail() +
                                    " | " + e.getDepartment() + " | " + e.getSalary());
                        }
                    }
                }
                case 5 -> {
                    System.out.print("Enter Employee ID to update: ");
                    int id = readInt(sc);
                    Employee emp = employeeDAO.getEmployeeById(id);
                    if (emp == null) {
                        System.out.println("Employee not found with this id" +id);
                        break;
                    }

                    System.out.print("New Name: ");
                    emp.setEmpName(sc.nextLine());

                    System.out.print("New Email: ");
                    emp.setEmail(sc.nextLine());

                    System.out.print("New Phone: ");
                    emp.setPhone(sc.nextLine());

                    System.out.print("New Department: ");
                    emp.setDepartment(sc.nextLine());

                    System.out.print("New Designation: ");
                    emp.setDesignation(sc.nextLine());

                    System.out.print("New Salary: ");
                    emp.setSalary(sc.nextBigDecimal());
                    sc.nextLine();

                    if (employeeDAO.updateEmployee(emp)) {
                        System.out.println("Employee updated!");
                    } else {
                        System.out.println("Failed to update employee");
                    }
                }
                case 6 -> {
                    System.out.print("Enter Employee ID to delete: ");
                    int id = readInt(sc);
                    if (employeeDAO.deleteEmployee(id)) {
                        System.out.println("Employee deleted!");
                    } else {
                        System.out.println("Employee not found with this id "+id);
                    }
                }
                case 0 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid choice");
            }
        } while (choice != 0);

        sc.close();
    }
}
