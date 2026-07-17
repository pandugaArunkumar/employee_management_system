package com.example.employeemanagement.service;

import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.employeemanagement.dto.EmployeeRequest;
import com.example.employeemanagement.dto.EmployeeSearchRequest;
import com.example.employeemanagement.model.Employee;

public interface EmployeeService {
    Employee createEmployee(EmployeeRequest request);
    Employee updateEmployee(String id, EmployeeRequest request);
    void deleteEmployee(String id);
    Employee getEmployeeById(String id);
    Page<Employee> getAllEmployees(Pageable pageable);
    Page<Employee> searchEmployees(String term, Pageable pageable);
    Page<Employee> searchEmployees(EmployeeSearchRequest request, Pageable pageable);
    List<Employee> findByDepartment(String department);
    List<Employee> findByStatus(String status);
    Map<String, Object> getDashboardStats();
    Map<String, Object> getReports();
}
