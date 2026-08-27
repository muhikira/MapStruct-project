/*
 * Brief: REST controller exposing Employee records as users for the HRMS demo.
 * Notes: Uses MapStruct mappers and repository-backed persistence, with an
 *        in-memory fallback for lightweight tests and demonstrations.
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
import com.muhikira.mapstruct.hrms.repository.EmployeeRepository;
import com.muhikira.mapstruct.hrms.repository.DepartmentRepository;

import org.springframework.beans.factory.annotation.Autowired;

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
    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;
    private final Map<Long, Employee> users = new ConcurrentHashMap<>();
    private final AtomicLong idSequence = new AtomicLong();
    // Separate id source for the in-memory department fallback so that employees are
    // numbered starting at 1 (departments sharing idSequence would push the first
    // seeded employee to id 2, breaking lookups by id).
    private final AtomicLong departmentIdSequence = new AtomicLong();

    // Backward-compatible constructor so tests that construct the controller with
    // only mapper implementations continue to work (passes null for repositories).
    public UserController(EmployeeMapper employeeMapper,
                          EmployeeCreateMapper employeeCreateMapper,
                          DepartmentMapper departmentMapper) {
        this(employeeMapper, employeeCreateMapper, departmentMapper, null, null);
    }

    @Autowired
    public UserController(EmployeeMapper employeeMapper,
                           EmployeeCreateMapper employeeCreateMapper,
                           DepartmentMapper departmentMapper,
                           EmployeeRepository employeeRepository,
                           DepartmentRepository departmentRepository) {
        this.employeeMapper = employeeMapper;
        this.employeeCreateMapper = employeeCreateMapper;
        this.departmentMapper = departmentMapper;
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
        seedSampleUsers();
    }

    @GetMapping
    // Brief: Return all known users as DTOs by mapping domain objects to DTOs.
    public List<EmployeeDto> getAllUsers() {
        if (employeeRepository != null) {
            return employeeRepository.findAll().stream().map(employeeMapper::toDto).toList();
        }
        return users.values().stream().map(employeeMapper::toDto).toList();
    }

    @GetMapping("/{id}")
    // Brief: Fetch a single user by id and return 404 if not found.
    public ResponseEntity<EmployeeDto> getUser(@PathVariable Long id) {
        if (employeeRepository != null) {
            return employeeRepository.findById(id)
                    .map(emp -> ResponseEntity.ok(employeeMapper.toDto(emp)))
                    .orElse(ResponseEntity.notFound().build());
        }
        Employee employee = users.get(id);
        if (employee == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(employeeMapper.toDto(employee));
    }

    @GetMapping("/{id}/department")
    // Brief: Return the department DTO for the requested user, or 404 if missing.
    public ResponseEntity<DepartmentDto> getUserDepartment(@PathVariable Long id) {
        if (employeeRepository != null) {
            return employeeRepository.findById(id)
                    .map(emp -> emp.getDepartment() == null ? null : departmentMapper.toDto(emp.getDepartment()))
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        }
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
        if (employeeRepository != null) {
            // Save via repository so the DB assigns an id and persistence is used for tests.
            Employee saved = employeeRepository.save(employee);
            return ResponseEntity.status(HttpStatus.CREATED).body(employeeMapper.toDto(saved));
        }
        employee.setId(idSequence.incrementAndGet());
        users.put(employee.getId(), employee);
        return ResponseEntity.status(HttpStatus.CREATED).body(employeeMapper.toDto(employee));
    }

    // Brief: Accept a full EmployeeDto, map to entity, attach existing Department when provided, and save.
    @PostMapping("/full")
    public ResponseEntity<EmployeeDto> createFullUser(@RequestBody EmployeeDto employeeDto) {
        Employee employee = employeeMapper.toEntity(employeeDto);
        if (employeeRepository == null) {
            // Fallback: populate in-memory store
            employee.setId(idSequence.incrementAndGet());
            if (employee.getDepartment() != null && employee.getDepartment().getId() == null) {
                employee.getDepartment().setId(departmentIdSequence.incrementAndGet());
            }
            users.put(employee.getId(), employee);
            return ResponseEntity.status(HttpStatus.CREATED).body(employeeMapper.toDto(employee));
        }

        // If DTO included a department id, try to load the managed Department and use it
        if (employeeDto.getDepartment() != null && employeeDto.getDepartment().getId() != null) {
            departmentRepository.findById(employeeDto.getDepartment().getId()).ifPresent(employee::setDepartment);
        }

        Employee saved = employeeRepository.save(employee);
        return ResponseEntity.status(HttpStatus.CREATED).body(employeeMapper.toDto(saved));
    }

    // Brief: Populate the database with a minimal sample department and employee for demos.
    private void seedSampleUsers() {
        Department engineering = Department.builder().name("Engineering").code("ENG").build();
        if (departmentRepository != null) {
            engineering = departmentRepository.save(engineering);
        } else {
            engineering.setId(departmentIdSequence.incrementAndGet());
        }

        Employee ada = Employee.builder()
                .firstName("Ada")
                .lastName("Lovelace")
                .gender(Gender.FEMALE)
                .email("ada@hrms.io")
                .department(engineering)
                .status(EmploymentStatus.ACTIVE)
                .hireDate(LocalDate.of(2020, 1, 1))
                .build();

        if (employeeRepository != null) {
            employeeRepository.save(ada);
        } else {
            ada.setId(idSequence.incrementAndGet());
            users.put(ada.getId(), ada);
        }
    }
}
