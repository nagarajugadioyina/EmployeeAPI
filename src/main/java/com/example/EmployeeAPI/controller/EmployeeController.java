package com.example.EmployeeAPI.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.EmployeeAPI.entity.Employee;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private List<Employee> employees = new ArrayList<>();

    public EmployeeController() {

        employees.add(new Employee(1, "Nagaraju", "IT", 30000));
        employees.add(new Employee(2, "Rahul", "HR", 25000));
        employees.add(new Employee(3, "Kiran", "Finance", 35000));
    }

    // Get all employees
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employees;
    }

    // Get employee by ID
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable int id) {

        return employees.stream()
                .filter(emp -> emp.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // Add employee
    @PostMapping
    public String addEmployee(@RequestBody Employee employee) {

        employees.add(employee);

        return "Employee added successfully";
    }

    // Update employee
    @PutMapping("/{id}")
    public String updateEmployee(@PathVariable int id,
                                 @RequestBody Employee updatedEmployee) {

        for (Employee employee : employees) {

            if (employee.getId() == id) {

                employee.setName(updatedEmployee.getName());
                employee.setDepartment(updatedEmployee.getDepartment());
                employee.setSalary(updatedEmployee.getSalary());

                return "Employee updated successfully";
            }
        }

        return "Employee not found";
    }

    // Delete employee
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id) {

        boolean removed = employees.removeIf(emp -> emp.getId() == id);

        return removed ? "Employee deleted successfully" : "Employee not found";
    }
    @GetMapping("/message")
    public String getMessage() {
        return "Welcome to Employee Management System";
    }
    
}


