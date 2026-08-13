package com.muhikira.mapstruct.hrms.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import com.muhikira.mapstruct.hrms.domain.Department;
import com.muhikira.mapstruct.hrms.domain.Employee;
import com.muhikira.mapstruct.hrms.dto.EmployeeSummaryDto;
import com.muhikira.mapstruct.hrms.mapper.support.DateFormatMapper;

class EmployeeSummaryMapperTest {

    private final EmployeeSummaryMapper mapper = new EmployeeSummaryMapperImpl(new DateFormatMapper());

    @Test
    void flattensNestedFieldAndFormatsDateViaNamedMethod() {
        Employee employee = Employee.builder()
                .id(1L)
                .firstName("Ada")
                .lastName("Lovelace")
                .department(Department.builder().name("Engineering").build())
                .hireDate(LocalDate.of(2022, 3, 15))
                .build();

        EmployeeSummaryDto dto = mapper.toSummaryDto(employee);

        assertEquals("Ada Lovelace", dto.getFullName());
        assertEquals("Engineering", dto.getDepartmentName());
        assertEquals("15-Mar-2022", dto.getHireDateFormatted());
    }
}
