/*
 * Brief: Base mapper for LeaveRequest -> LeaveRequestDto. A decorator fills
 * computed fields like durationDays so core mapping stays clean.
 */
package com.muhikira.mapstruct.hrms.mapper;

import org.mapstruct.DecoratedWith;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import com.muhikira.mapstruct.hrms.domain.Employee;
import com.muhikira.mapstruct.hrms.domain.LeaveRequest;
import com.muhikira.mapstruct.hrms.dto.LeaveRequestDto;
import com.muhikira.mapstruct.hrms.mapper.config.CentralMapperConfig;

/**
 * Base mapping only; the computed {@code durationDays} field is filled in by
 * {@link LeaveRequestMapperDecorator} (decorator pattern via {@code @DecoratedWith}).
 */
@Mapper(config = CentralMapperConfig.class)
@DecoratedWith(LeaveRequestMapperDecorator.class)
public interface LeaveRequestMapper {

    @Mapping(target = "employeeFullName", source = "employee", qualifiedByName = "employeeFullName")
    @Mapping(target = "durationDays", ignore = true)
    LeaveRequestDto toDto(LeaveRequest leaveRequest);

    @Named("employeeFullName")
    // Brief: Produce a readable full name for the employee (used in DTOs).
    default String employeeFullName(Employee employee) {
        return employee == null ? null : employee.getFirstName() + " " + employee.getLastName();
    }
}
