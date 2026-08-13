/*
 * Brief: Lightweight summary DTO for Employee listings (full name, department, hire date).
 */
package com.muhikira.mapstruct.hrms.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeSummaryDto {
    private Long id;
    private String fullName;
    private String departmentName;
    private String hireDateFormatted;
}
