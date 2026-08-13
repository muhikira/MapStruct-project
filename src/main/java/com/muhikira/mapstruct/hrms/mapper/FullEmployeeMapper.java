/*
 * Brief: Composes Employee and ContactInfo into a single FullEmployee DTO.
 * Purpose: Demonstrates mapping from multiple source objects into one DTO.
 */
package com.muhikira.mapstruct.hrms.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.muhikira.mapstruct.hrms.domain.ContactInfo;
import com.muhikira.mapstruct.hrms.domain.Employee;
import com.muhikira.mapstruct.hrms.dto.FullEmployeeDto;
import com.muhikira.mapstruct.hrms.mapper.config.CentralMapperConfig;

/**
 * Demonstrates multi-source mapping: two independent source objects
 * ({@link Employee} and {@link ContactInfo}) merged into a single target DTO.
 */
@Mapper(config = CentralMapperConfig.class)
public interface FullEmployeeMapper {

    @Mapping(target = "id", source = "employee.id")
    @Mapping(target = "firstName", source = "employee.firstName")
    @Mapping(target = "lastName", source = "employee.lastName")
    @Mapping(target = "email", source = "contact.email")
    @Mapping(target = "phone", source = "contact.phone")
    @Mapping(target = "emergencyContact", source = "contact.emergencyContact")
    // Brief: Merge Employee and ContactInfo into a single convenience DTO.
    FullEmployeeDto toFullDto(Employee employee, ContactInfo contact);
}
