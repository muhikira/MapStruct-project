/*
 * Brief: Domain representation of a Department with a list of employees.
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
public class Department {
    private Long id;
    private String name;
    private String code;
    private List<Employee> employees;
}
