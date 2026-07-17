package com.example.employeemanagement.utility;

import java.time.LocalDate;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.employeemanagement.model.Admin;
import com.example.employeemanagement.model.Department;
import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.repository.AdminRepository;
import com.example.employeemanagement.repository.DepartmentRepository;
import com.example.employeemanagement.repository.EmployeeRepository;

@Component
public class DataSeeder implements CommandLineRunner {

    private final AdminRepository adminRepository;
    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;

    public DataSeeder(AdminRepository adminRepository, DepartmentRepository departmentRepository, EmployeeRepository employeeRepository) {
        this.adminRepository = adminRepository;
        this.departmentRepository = departmentRepository;
        this.employeeRepository = employeeRepository;
    }

    @Override
    public void run(String... args) {
        if (adminRepository.count() == 0) {
            adminRepository.save(new Admin("admin", "admin123"));
        }

        if (departmentRepository.count() == 0) {
            departmentRepository.save(new Department("Engineering", "Software engineering team", true));
            departmentRepository.save(new Department("HR", "Human resources team", true));
            departmentRepository.save(new Department("Finance", "Finance operations", true));
        }

        if (employeeRepository.count() == 0) {
            Employee e1 = new Employee();
            e1.setEmployeeId("EMP001");
            e1.setFullName("John Smith");
            e1.setEmail("john.smith@example.com");
            e1.setPhoneNumber("9876543210");
            e1.setGender("Male");
            e1.setAge(35);
            e1.setDepartment("Engineering");
            e1.setDesignation("Senior Engineer");
            e1.setSalary(120000.0);
            e1.setJoiningDate(LocalDate.of(2020, 1, 10));
            e1.setAddress("1 Main Street");
            e1.setCity("New York");
            e1.setState("NY");
            e1.setCountry("USA");
            e1.setSkills(List.of("Java", "Spring Boot", "MongoDB"));
            e1.setStatus("ACTIVE");

            Employee e2 = new Employee();
            e2.setEmployeeId("EMP002");
            e2.setFullName("Sara Lee");
            e2.setEmail("sara.lee@example.com");
            e2.setPhoneNumber("9123456780");
            e2.setGender("Female");
            e2.setAge(28);
            e2.setDepartment("HR");
            e2.setDesignation("HR Manager");
            e2.setSalary(80000.0);
            e2.setJoiningDate(LocalDate.of(2023, 5, 15));
            e2.setAddress("12 River Road");
            e2.setCity("Chicago");
            e2.setState("IL");
            e2.setCountry("USA");
            e2.setSkills(List.of("Recruitment", "HRMS", "Communication"));
            e2.setStatus("ACTIVE");

            employeeRepository.saveAll(List.of(e1, e2));
        }
    }
}
