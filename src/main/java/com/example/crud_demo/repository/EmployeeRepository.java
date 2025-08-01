package com.example.crud_demo.repository;

import com.example.crud_demo.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    // Spring Data JPA provides all basic CRUD operations
    // You can add custom query methods if needed
}
