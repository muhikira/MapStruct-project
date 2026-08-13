package com.muhikira.mapstruct.hrms.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.muhikira.mapstruct.hrms.domain.ContactInfo;
import com.muhikira.mapstruct.hrms.domain.Employee;
import com.muhikira.mapstruct.hrms.dto.FullEmployeeDto;

class FullEmployeeMapperTest {

    private final FullEmployeeMapper mapper = new FullEmployeeMapperImpl();

    @Test
    void mergesTwoIndependentSourceObjectsIntoOneDto() {
        Employee employee = Employee.builder().id(1L).firstName("Ada").lastName("Lovelace").build();
        ContactInfo contact = ContactInfo.builder()
                .email("ada@hrms.io")
                .phone("123")
                .emergencyContact("Charles Babbage")
                .build();

        FullEmployeeDto dto = mapper.toFullDto(employee, contact);

        assertEquals("Ada", dto.getFirstName());
        assertEquals("ada@hrms.io", dto.getEmail());
        assertEquals("Charles Babbage", dto.getEmergencyContact());
    }
}
