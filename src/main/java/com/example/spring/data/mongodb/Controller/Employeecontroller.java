package com.example.spring.data.mongodb.Controller;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class Employeecontroller<Employee> {

    @SuppressWarnings("rawtypes")
    @Autowired
    private EmployeeRepository employeeRepository;

    // Show form page
    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("employee", new Object());
        return "index";
    }

    // Handle form submission
    @SuppressWarnings("unchecked")
    @PostMapping("/add")
    public String addEmployee(@ModelAttribute Employee employee) {
        employeeRepository.save(employee);
        return "redirect:/all";
    }

    // Show all employees in a table
    @GetMapping("/all")
    public String getAllEmployees(Model model) {
        @SuppressWarnings("unchecked")
        List<Employee> employees = (List<Employee>) employeeRepository.findAll();
        model.addAttribute("employees", employees);
        return "displayAll";
    }

    // Show employee by ID
    @GetMapping("/display/{id}")
    public String getEmployeeById(@PathVariable("id") String employeeId, Model model) {
        @SuppressWarnings("unchecked")
        Optional<Employee> employee = (Optional<Employee>) employeeRepository.findById(employeeId);
        employee.ifPresent(value -> model.addAttribute("employee", value));
        return "displayById";
    }
}