/*
 * Brief: MapStruct mapper for creating Employee entities from incoming requests.
 * Notes: Uses constants and expressions to populate defaults; intentionally simple.
 */
package com.muhikira.mapstruct.hrms.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.muhikira.mapstruct.hrms.domain.Employee;
import com.muhikira.mapstruct.hrms.dto.EmployeeCreateRequest;
import com.muhikira.mapstruct.hrms.mapper.config.CentralMapperConfig;

/**
 * Demonstrates: {@code @Mapping(ignore = true)}, {@code constant}, {@code expression}
 * and {@code defaultValue}, all on a single target-generating mapping method.
 */
@Mapper(config = CentralMapperConfig.class, uses = {AddressMapper.class, GenderMapper.class})
public interface EmployeeCreateMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "department", ignore = true)
    @Mapping(target = "status", constant = "ACTIVE")
    @Mapping(target = "salary", constant = "0")
    @Mapping(target = "hireDate", expression = "java(java.time.LocalDate.now())")
    @Mapping(target = "phone", defaultValue = "N/A")
    // Brief: Create an Employee entity from the incoming creation request, applying defaults.
    Employee toEntity(EmployeeCreateRequest request);
}
