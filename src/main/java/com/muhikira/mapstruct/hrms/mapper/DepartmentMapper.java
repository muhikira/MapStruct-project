/*
 * Brief: Mapper to convert Department <-> DepartmentDto. Relies on EmployeeMapper
 * to map nested employee lists without extra ceremony.
 */
package com.muhikira.mapstruct.hrms.mapper;

import org.mapstruct.Mapper;

import com.muhikira.mapstruct.hrms.domain.Department;
import com.muhikira.mapstruct.hrms.dto.DepartmentDto;
import com.muhikira.mapstruct.hrms.mapper.config.CentralMapperConfig;

/**
 * Demonstrates collection mapping: {@code List<Employee> -> List<EmployeeDto>}
 * is handled automatically by MapStruct via the composed {@link EmployeeMapper}.
 */
@Mapper(config = CentralMapperConfig.class, uses = {EmployeeMapper.class})
public interface DepartmentMapper {

    // Brief: Map a Department entity to its DTO, including employee collection mapping.
    DepartmentDto toDto(Department department);

    // Brief: Map a DepartmentDto back to the domain entity.
    Department toEntity(DepartmentDto departmentDto);
}
