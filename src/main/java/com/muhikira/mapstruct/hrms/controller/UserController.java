/*
 * Brief: Simple in-memory REST controller exposing Employee endpoints for demos.
 * Notes: Uses mappers to translate between domain objects and DTOs; not a full app.
 */
package com.muhikira.mapstruct.hrms.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.muhikira.mapstruct.hrms.domain.Department;
import com.muhikira.mapstruct.hrms.domain.Employee;
import com.muhikira.mapstruct.hrms.domain.enums.EmploymentStatus;
import com.muhikira.mapstruct.hrms.domain.enums.Gender;
import com.muhikira.mapstruct.hrms.dto.DepartmentDto;
import com.muhikira.mapstruct.hrms.dto.EmployeeCreateRequest;
import com.muhikira.mapstruct.hrms.dto.EmployeeDto;
import com.muhikira.mapstruct.hrms.mapper.DepartmentMapper;
import com.muhikira.mapstruct.hrms.mapper.EmployeeCreateMapper;
import com.muhikira.mapstruct.hrms.mapper.EmployeeMapper;

/**
 * There is no separate "User" concept in this HRMS domain, so this controller treats
 * an Employee as the "user" being exposed over REST. It wires together the mappers
 * built for MapStruct practice ({@link EmployeeMapper}, {@link EmployeeCreateMapper},
 * {@link DepartmentMapper}) to show them driven from a web layer instead of unit tests.
 * Storage is an in-memory map since no repository layer exists yet.
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final EmployeeMapper employeeMapper;
    private final EmployeeCreateMapper employeeCreateMapper;
    private final DepartmentMapper departmentMapper;
    private final Map<Long, Employee> users = new ConcurrentHashMap<>();
    private final AtomicLong idSequence = new AtomicLong();

    public UserController(EmployeeMapper employeeMapper,
                           EmployeeCreateMapper employeeCreateMapper,
                           DepartmentMapper departmentMapper) {
        this.employeeMapper = employeeMapper;
        this.employeeCreateMapper = employeeCreateMapper;
        this.departmentMapper = departmentMapper;
        seedSampleUsers();
    }

    @GetMapping
    // Brief: Return all known users as DTOs by mapping domain objects to DTOs.
    public List<EmployeeDto> getAllUsers() {
        return users.values().stream().map(employeeMapper::toDto).toList();
    }

    @GetMapping("/{id}")
    // Brief: Fetch a single user by id and return 404 if not found.
    public ResponseEntity<EmployeeDto> getUser(@PathVariable Long id) {
        Employee employee = users.get(id);
        if (employee == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(employeeMapper.toDto(employee));
    }

    @GetMapping("/{id}/department")
    // Brief: Return the department DTO for the requested user, or 404 if missing.
    public ResponseEntity<DepartmentDto> getUserDepartment(@PathVariable Long id) {
        Employee employee = users.get(id);
        if (employee == null || employee.getDepartment() == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(departmentMapper.toDto(employee.getDepartment()));
    }

    @PostMapping
    // Brief: Create a new employee from the request payload, assign an id, and return 201.
    public ResponseEntity<EmployeeDto> createUser(@RequestBody EmployeeCreateRequest request) {
        Employee employee = employeeCreateMapper.toEntity(request);
        employee.setId(idSequence.incrementAndGet());
        users.put(employee.getId(), employee);
        return ResponseEntity.status(HttpStatus.CREATED).body(employeeMapper.toDto(employee));
    }

    // Brief: Populate the in-memory store with a minimal sample employee for demos.
    private void seedSampleUsers() {
        Department engineering = Department.builder().id(1L).name("Engineering").code("ENG").build();

        Employee ada = Employee.builder()
                .id(idSequence.incrementAndGet())
                .firstName("Ada")
                .lastName("Lovelace")
                .gender(Gender.FEMALE)
                .email("ada@hrms.io")
                .department(engineering)
                .status(EmploymentStatus.ACTIVE)
                .hireDate(LocalDate.of(2020, 1, 1))
                .build();

        users.put(ada.getId(), ada);
    }
}
