package com.example.spring.data.mongodb.Repository;


import org.springframework.data.mongodb.repository.MongoRepository;

public interface EmployeeRepository<Employee> extends MongoRepository<Employee, String> {
}