package com.example.spring.data.mongodb.Controller;

import java.util.List;
import java.util.Optional;

public class EmployeeRepository<Employee> {

    @SuppressWarnings("hiding")
    public <Employee> void save(Employee employee) {
        
        throw new UnsupportedOperationException("Unimplemented method 'save'");
    }

    public List<Employee> findAll() {
    
        throw new UnsupportedOperationException("Unimplemented method 'findAll'");
    }

    public Optional<Employee> findById(String employeeId) {
        
        throw new UnsupportedOperationException("Unimplemented method 'findById'");
    }

}
