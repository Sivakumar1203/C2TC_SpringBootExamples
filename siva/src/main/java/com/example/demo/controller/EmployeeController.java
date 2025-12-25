package com.example.demo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private List<Employee> employees = new ArrayList<>();
    private int idCounter = 1;

    // GET all employees
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employees;
    }

    // GET employee by ID
    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable int id) {
        return employees.stream()
                .filter(emp -> emp.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // POST add employee
    @PostMapping
    public Employee addEmployee(@RequestBody Employee emp) {
        emp.setId(idCounter++);
        employees.add(emp);
        return emp;
    }

    // PUT update employee
    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable int id,
                                   @RequestBody Employee emp) {
        for (Employee e : employees) {
            if (e.getId() == id) {
                e.setName(emp.getName());
                e.setRole(emp.getRole());
                e.setSalary(emp.getSalary());
                return e;
            }
        }
        return null;
    }

    // DELETE employee
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id) {
        employees.removeIf(emp -> emp.getId() == id);
        return "Employee deleted with ID " + id;
    }
}

/* Simple Employee Model */
class Employee {
    private int id;
    private String name;
    private String role;
    private double salary;

    // Getters and Setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getRole() {
        return role;
    }
    public void setRole(String role) {
        this.role = role;
    }
    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
}
