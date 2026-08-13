package com.muhikira.mapstruct.hrms.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import com.muhikira.mapstruct.hrms.domain.Employee;
import com.muhikira.mapstruct.hrms.domain.enums.EmploymentStatus;
import com.muhikira.mapstruct.hrms.dto.EmployeeCreateRequest;
import com.muhikira.mapstruct.hrms.dto.enums.GenderDto;

class EmployeeCreateMapperTest {

    private final EmployeeCreateMapper mapper = new EmployeeCreateMapperImpl(new AddressMapperImpl(), new GenderMapperImpl());

    @Test
    void appliesIgnoreConstantExpressionAndDefaultValue() {
        EmployeeCreateRequest request = EmployeeCreateRequest.builder()
                .firstName("New")
                .lastName("Hire")
                .gender(GenderDto.M)
                .email("new.hire@hrms.io")
                .build();

        Employee employee = mapper.toEntity(request);

        assertNull(employee.getId());
        assertEquals(EmploymentStatus.ACTIVE, employee.getStatus());
        assertEquals(new BigDecimal("0"), employee.getSalary());
        assertEquals(LocalDate.now(), employee.getHireDate());
        assertEquals("N/A", employee.getPhone());
    }
}
