/*
 * Brief: Main employee mapper handling entity <-> DTO conversions and partial updates.
 * Notes: Avoids cycles by ignoring nested employee lists where appropriate.
 */
package com.muhikira.mapstruct.hrms.mapper;

import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.muhikira.mapstruct.hrms.domain.Department;
import com.muhikira.mapstruct.hrms.domain.Employee;
import com.muhikira.mapstruct.hrms.dto.DepartmentDto;
import com.muhikira.mapstruct.hrms.dto.EmployeeDto;
import com.muhikira.mapstruct.hrms.mapper.config.CentralMapperConfig;

/**
 * Demonstrates: nested object mapping, enum mapping via a composed mapper,
 * {@code @InheritInverseConfiguration}, and partial updates via {@code @MappingTarget}.
 */
@Mapper(config = CentralMapperConfig.class, uses = {AddressMapper.class, GenderMapper.class})
public interface EmployeeMapper {

    EmployeeDto toDto(Employee employee);

    @InheritInverseConfiguration(name = "toDto")
    Employee toEntity(EmployeeDto employeeDto);

    void updateEmployeeFromDto(EmployeeDto employeeDto, @MappingTarget Employee employee);

    // Department is mapped without its "employees" list here to avoid an
    // Employee <-> Department <-> Employee mapping cycle.
    @Mapping(target = "employees", ignore = true)
    DepartmentDto departmentToDepartmentDto(Department department);

    @InheritInverseConfiguration(name = "departmentToDepartmentDto")
    Department departmentDtoToDepartment(DepartmentDto departmentDto);
}
