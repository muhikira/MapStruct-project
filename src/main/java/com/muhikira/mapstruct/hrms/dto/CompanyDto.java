/*
 * Brief: DTO for Company, containing a list of departments.
 * Purpose: Flattened view used by controllers and clients.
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
public class CompanyDto {
    private Long id;
    private String name;
    private List<DepartmentDto> departments;
}
