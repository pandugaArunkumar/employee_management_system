package com.example.employeemanagement.repository;

import com.example.employeemanagement.model.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends MongoRepository<Employee, String> {
    Optional<Employee> findByEmployeeId(String employeeId);
    Optional<Employee> findByEmail(String email);
    Page<Employee> findAll(Pageable pageable);
    List<Employee> findByDepartment(String department);
    List<Employee> findByStatus(String status);

    @Query("{ $or: [ { 'fullName': { $regex: ?0, $options: 'i' } }, { 'department': { $regex: ?0, $options: 'i' } }, { 'skills': { $elemMatch: { $regex: ?0, $options: 'i' } } }, { 'status': { $regex: ?0, $options: 'i' } } ] }")
    Page<Employee> searchEmployees(String term, Pageable pageable);
}
