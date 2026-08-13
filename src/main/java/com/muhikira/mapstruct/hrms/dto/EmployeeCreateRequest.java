/*
 * Brief: Incoming request payload for creating a new Employee.
 * Purpose: Keeps API input separate from the domain entity.
 */
package com.muhikira.mapstruct.hrms.dto;

import java.time.LocalDate;

import com.muhikira.mapstruct.hrms.dto.enums.GenderDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeCreateRequest {
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private GenderDto gender;
    private String email;
    private String phone;
    private AddressDto address;
}
