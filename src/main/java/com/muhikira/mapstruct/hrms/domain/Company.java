/*
 * Brief: Domain model for Company containing departments.
 */
package com.muhikira.mapstruct.hrms.domain;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Company {
    private Long id;
    private String name;
    private List<Department> departments;
}
