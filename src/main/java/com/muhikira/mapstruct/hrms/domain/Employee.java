/*
 * Brief: Core Employee domain model with basic personal and employment fields.
 */
package com.muhikira.mapstruct.hrms.domain;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.muhikira.mapstruct.hrms.domain.enums.EmploymentStatus;
import com.muhikira.mapstruct.hrms.domain.enums.Gender;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
    private Long id;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private Gender gender;
    private String email;
    private String phone;
    private Address address;
    private Department department;
    private BigDecimal salary;
    private EmploymentStatus status;
    private LocalDate hireDate;
}
