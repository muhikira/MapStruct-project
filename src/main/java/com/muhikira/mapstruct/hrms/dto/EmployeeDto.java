/*
 * Brief: DTO carrying full employee information used across the API layer.
 * Notes: Uses Lombok for boilerplate; fields mirror the domain model closely.
 */
package com.muhikira.mapstruct.hrms.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.muhikira.mapstruct.hrms.domain.enums.EmploymentStatus;
import com.muhikira.mapstruct.hrms.dto.enums.GenderDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDto {
    private Long id;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private GenderDto gender;
    private String email;
    private String phone;
    private AddressDto address;
    private DepartmentDto department;
    private BigDecimal salary;
    private EmploymentStatus status;
    private LocalDate hireDate;
}
