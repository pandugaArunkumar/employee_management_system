package com.example.employeemanagement.service;

import com.example.employeemanagement.dto.DepartmentRequest;
import com.example.employeemanagement.model.Department;

import java.util.List;

public interface DepartmentService {
    Department createDepartment(DepartmentRequest request);
    Department updateDepartment(String id, DepartmentRequest request);
    void deleteDepartment(String id);
    Department getDepartmentById(String id);
    List<Department> getAllDepartments();
}
