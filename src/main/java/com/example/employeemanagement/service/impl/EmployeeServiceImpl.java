package com.example.employeemanagement.service.impl;

import java.time.YearMonth;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.employeemanagement.dto.EmployeeRequest;
import com.example.employeemanagement.dto.EmployeeSearchRequest;
import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.repository.EmployeeRepository;
import com.example.employeemanagement.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public Employee createEmployee(EmployeeRequest request) {
        Employee employee = new Employee();
        employee.setEmployeeId(request.getEmployeeId());
        employee.setFullName(request.getFullName());
        employee.setEmail(request.getEmail());
        employee.setPhoneNumber(request.getPhoneNumber());
        employee.setGender(request.getGender());
        employee.setAge(request.getAge());
        employee.setDepartment(request.getDepartment());
        employee.setDesignation(request.getDesignation());
        employee.setSalary(request.getSalary());
        employee.setJoiningDate(request.getJoiningDate());
        employee.setAddress(request.getAddress());
        employee.setCity(request.getCity());
        employee.setState(request.getState());
        employee.setCountry(request.getCountry());
        employee.setSkills(request.getSkills());
        employee.setStatus(request.getStatus());
        return employeeRepository.save(employee);
    }

    @Override
    public Employee updateEmployee(String id, EmployeeRequest request) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
        employee.setEmployeeId(request.getEmployeeId());
        employee.setFullName(request.getFullName());
        employee.setEmail(request.getEmail());
        employee.setPhoneNumber(request.getPhoneNumber());
        employee.setGender(request.getGender());
        employee.setAge(request.getAge());
        employee.setDepartment(request.getDepartment());
        employee.setDesignation(request.getDesignation());
        employee.setSalary(request.getSalary());
        employee.setJoiningDate(request.getJoiningDate());
        employee.setAddress(request.getAddress());
        employee.setCity(request.getCity());
        employee.setState(request.getState());
        employee.setCountry(request.getCountry());
        employee.setSkills(request.getSkills());
        employee.setStatus(request.getStatus());
        return employeeRepository.save(employee);
    }

    @Override
    public void deleteEmployee(String id) {
        employeeRepository.deleteById(id);
    }

    @Override
    public Employee getEmployeeById(String id) {
        return employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    @Override
    public Page<Employee> getAllEmployees(Pageable pageable) {
        return employeeRepository.findAll(pageable);
    }

    @Override
    public Page<Employee> searchEmployees(String term, Pageable pageable) {
        return employeeRepository.searchEmployees(term, pageable);
    }

    @Override
    public Page<Employee> searchEmployees(EmployeeSearchRequest request, Pageable pageable) {
        List<Employee> employees = employeeRepository.findAll();
        List<Employee> filtered = employees.stream()
                .filter(employee -> matchesSearchCriteria(employee, request))
                .sorted(buildComparator(pageable.getSort()))
                .toList();

        int start = (int) pageable.getOffset();
        int end = Math.min(start + pageable.getPageSize(), filtered.size());
        List<Employee> pageContent = start >= filtered.size() ? List.of() : filtered.subList(start, end);
        return new org.springframework.data.domain.PageImpl<>(pageContent, pageable, filtered.size());
    }

    private Comparator<Employee> buildComparator(Sort sort) {
        if (sort == null || sort.isUnsorted()) {
            return Comparator.comparing(Employee::getFullName, Comparator.nullsLast(String::compareToIgnoreCase));
        }

        Comparator<Employee> comparator = (left, right) -> 0;
        for (Sort.Order order : sort) {
            Comparator<Employee> propertyComparator = buildPropertyComparator(order.getProperty(), order.getDirection());
            comparator = comparator.thenComparing(propertyComparator);
        }
        return comparator;
    }

    private Comparator<Employee> buildPropertyComparator(String property, Sort.Direction direction) {
        Comparator<Employee> comparator = switch (property) {
            case "salary" -> Comparator.comparing(Employee::getSalary, Comparator.nullsLast(Double::compareTo));
            case "joiningDate" -> Comparator.comparing(Employee::getJoiningDate, Comparator.nullsLast(java.time.LocalDate::compareTo));
            case "department" -> Comparator.comparing(Employee::getDepartment, Comparator.nullsLast(String::compareToIgnoreCase));
            case "fullName" -> Comparator.comparing(Employee::getFullName, Comparator.nullsLast(String::compareToIgnoreCase));
            default -> Comparator.comparing(Employee::getFullName, Comparator.nullsLast(String::compareToIgnoreCase));
        };
        return direction == Sort.Direction.DESC ? comparator.reversed() : comparator;
    }

    public static boolean matchesSearchCriteria(Employee employee, EmployeeSearchRequest request) {
        if (request == null) {
            return true;
        }

        if (request.getName() != null && !request.getName().isBlank()) {
            String name = request.getName().toLowerCase();
            if (employee.getFullName() == null || !employee.getFullName().toLowerCase().contains(name)) {
                return false;
            }
        }

        if (request.getEmployeeId() != null && !request.getEmployeeId().isBlank()) {
            if (employee.getEmployeeId() == null || !employee.getEmployeeId().equalsIgnoreCase(request.getEmployeeId())) {
                return false;
            }
        }

        if (request.getDepartment() != null && !request.getDepartment().isBlank()) {
            if (employee.getDepartment() == null || !employee.getDepartment().equalsIgnoreCase(request.getDepartment())) {
                return false;
            }
        }

        if (request.getStatus() != null && !request.getStatus().isBlank()) {
            if (employee.getStatus() == null || !employee.getStatus().equalsIgnoreCase(request.getStatus())) {
                return false;
            }
        }

        if (request.getSkills() != null && !request.getSkills().isBlank()) {
            String skill = request.getSkills().toLowerCase();
            boolean hasSkill = employee.getSkills() != null && employee.getSkills().stream()
                    .anyMatch(existing -> existing != null && existing.toLowerCase().contains(skill));
            if (!hasSkill) {
                return false;
            }
        }

        if (request.getMinSalary() != null && (employee.getSalary() == null || employee.getSalary() < request.getMinSalary())) {
            return false;
        }

        if (request.getMaxSalary() != null && (employee.getSalary() == null || employee.getSalary() > request.getMaxSalary())) {
            return false;
        }

        return true;
    }

    @Override
    public List<Employee> findByDepartment(String department) {
        return employeeRepository.findByDepartment(department);
    }

    @Override
    public List<Employee> findByStatus(String status) {
        return employeeRepository.findByStatus(status);
    }

    @Override
    public Map<String, Object> getDashboardStats() {
        List<Employee> employees = employeeRepository.findAll();
        long totalEmployees = employees.size();
        long activeEmployees = employees.stream().filter(e -> "ACTIVE".equalsIgnoreCase(e.getStatus())).count();
        long inactiveEmployees = totalEmployees - activeEmployees;
        long totalDepartments = employees.stream().map(Employee::getDepartment).distinct().count();

        Map<String, Long> departmentDistribution = employees.stream()
                .filter(e -> e.getDepartment() != null && !e.getDepartment().isBlank())
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));

        Map<String, Long> statusDistribution = employees.stream()
                .filter(e -> e.getStatus() != null && !e.getStatus().isBlank())
                .collect(Collectors.groupingBy(e -> e.getStatus().toUpperCase(), Collectors.counting()));

        Map<String, Object> stats = new HashMap<>();
        stats.put("totalEmployees", totalEmployees);
        stats.put("activeEmployees", activeEmployees);
        stats.put("inactiveEmployees", inactiveEmployees);
        stats.put("totalDepartments", totalDepartments);
        stats.put("departmentDistribution", departmentDistribution);
        stats.put("statusDistribution", statusDistribution);
        return stats;
    }

    @Override
    public Map<String, Object> getReports() {
        List<Employee> employees = employeeRepository.findAll();
        YearMonth currentMonth = YearMonth.now();

        Employee highestSalaryEmployee = employees.stream()
                .filter(e -> e.getSalary() != null)
                .max((e1, e2) -> Double.compare(e1.getSalary(), e2.getSalary()))
                .orElse(null);

        Employee lowestSalaryEmployee = employees.stream()
                .filter(e -> e.getSalary() != null)
                .min((e1, e2) -> Double.compare(e1.getSalary(), e2.getSalary()))
                .orElse(null);

        double averageSalary = employees.stream()
                .filter(e -> e.getSalary() != null)
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0.0);

        Map<String, Long> employeesByDepartment = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));

        long joinedThisMonth = employees.stream()
                .filter(e -> e.getJoiningDate() != null && YearMonth.from(e.getJoiningDate()).equals(currentMonth))
                .count();

        Map<String, Object> reports = new HashMap<>();
        reports.put("highestSalaryEmployee", highestSalaryEmployee);
        reports.put("lowestSalaryEmployee", lowestSalaryEmployee);
        reports.put("averageSalary", averageSalary);
        reports.put("employeesByDepartment", employeesByDepartment);
        reports.put("employeesJoinedThisMonth", joinedThisMonth);
        return reports;
    }
}
