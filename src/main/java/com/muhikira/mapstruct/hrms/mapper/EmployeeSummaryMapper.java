/*
 * Brief: Builds a compact employee summary DTO (name, department, hire date).
 * Notes: Uses a small date formatter helper for readable dates.
 */
package com.muhikira.mapstruct.hrms.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.muhikira.mapstruct.hrms.domain.Employee;
import com.muhikira.mapstruct.hrms.dto.EmployeeSummaryDto;
import com.muhikira.mapstruct.hrms.mapper.config.CentralMapperConfig;
import com.muhikira.mapstruct.hrms.mapper.support.DateFormatMapper;

/**
 * Demonstrates: {@code @Mapping(expression = ...)}, source flattening
 * ({@code department.name -> departmentName}), and a custom {@code @Named}
 * conversion method looked up via {@code qualifiedByName}.
 */
@Mapper(config = CentralMapperConfig.class, uses = {DateFormatMapper.class})
public interface EmployeeSummaryMapper {

    @Mapping(target = "fullName", expression = "java(employee.getFirstName() + \" \" + employee.getLastName())")
    @Mapping(source = "department.name", target = "departmentName")
    @Mapping(source = "hireDate", target = "hireDateFormatted", qualifiedByName = "dateToString")
    // Brief: Produce a compact summary DTO for listings and brief displays.
    EmployeeSummaryDto toSummaryDto(Employee employee);
}
