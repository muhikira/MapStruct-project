/*
 * Brief: Core Employee domain model with basic personal and employment fields.
 */
package com.muhikira.mapstruct.hrms.domain;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import com.muhikira.mapstruct.hrms.domain.enums.EmploymentStatus;
import com.muhikira.mapstruct.hrms.domain.enums.Gender;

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
@Entity
@Table(name = "employees")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private Gender gender;
    private String email;
    private String phone;
    @Embedded
    private Address address;
    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;
    private BigDecimal salary;
    private EmploymentStatus status;
    private LocalDate hireDate;
}
