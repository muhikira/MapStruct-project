/*
 * Brief: DTO representing a Department and its basic properties.
 * Notes: Simple Lombok-backed data holder used for API responses and mapping.
 */
package com.muhikira.mapstruct.hrms.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DepartmentDto {
    private Long id;
    private String name;
    private String code;
    private List<EmployeeDto> employees;
}
