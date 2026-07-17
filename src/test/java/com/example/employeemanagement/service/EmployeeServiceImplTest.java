package com.example.employeemanagement.service;

import java.time.LocalDate;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.example.employeemanagement.dto.EmployeeRequest;
import com.example.employeemanagement.dto.EmployeeSearchRequest;
import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.service.impl.EmployeeServiceImpl;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

class EmployeeServiceImplTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void shouldMatchEmployeeByNameAndSalaryRange() {
        Employee employee = new Employee();
        employee.setFullName("Alice Johnson");
        employee.setEmployeeId("EMP100");
        employee.setDepartment("Engineering");
        employee.setStatus("ACTIVE");
        employee.setSalary(95000.0);

        EmployeeSearchRequest request = new EmployeeSearchRequest();
        request.setName("alice");
        request.setMinSalary(90000.0);
        request.setMaxSalary(100000.0);

        assertTrue(EmployeeServiceImpl.matchesSearchCriteria(employee, request));
    }

    @Test
    void shouldNotMatchWhenSalaryIsOutsideRange() {
        Employee employee = new Employee();
        employee.setFullName("Alice Johnson");
        employee.setEmployeeId("EMP100");
        employee.setDepartment("Engineering");
        employee.setStatus("ACTIVE");
        employee.setSalary(50000.0);

        EmployeeSearchRequest request = new EmployeeSearchRequest();
        request.setName("alice");
        request.setMinSalary(90000.0);
        request.setMaxSalary(100000.0);

        assertFalse(EmployeeServiceImpl.matchesSearchCriteria(employee, request));
    }

    @Test
    void shouldRejectBlankPhoneNumberAndInvalidEmailAndSalary() {
        EmployeeRequest request = new EmployeeRequest();
        request.setEmployeeId("EMP001");
        request.setFullName("Jane Doe");
        request.setEmail("not-an-email");
        request.setPhoneNumber(" ");
        request.setGender("FEMALE");
        request.setAge(17);
        request.setDepartment("Engineering");
        request.setDesignation("Developer");
        request.setSalary(0.0);
        request.setJoiningDate(LocalDate.now());
        request.setAddress("123 Main Street");
        request.setCity("Seattle");
        request.setState("WA");
        request.setCountry("USA");
        request.setStatus("ACTIVE");

        Set<ConstraintViolation<EmployeeRequest>> violations = validator.validate(request);

        assertTrue(violations.stream().anyMatch(v -> "email".equals(v.getPropertyPath().toString())));
        assertTrue(violations.stream().anyMatch(v -> "phoneNumber".equals(v.getPropertyPath().toString())));
        assertTrue(violations.stream().anyMatch(v -> "age".equals(v.getPropertyPath().toString())));
        assertTrue(violations.stream().anyMatch(v -> "salary".equals(v.getPropertyPath().toString())));
    }
}
