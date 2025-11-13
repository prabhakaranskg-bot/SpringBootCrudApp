package com.spring.docker.rest.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.docker.rest.model.Employee;



public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}
