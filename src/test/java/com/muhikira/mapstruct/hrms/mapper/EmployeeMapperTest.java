package com.muhikira.mapstruct.hrms.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import com.muhikira.mapstruct.hrms.domain.Address;
import com.muhikira.mapstruct.hrms.domain.Department;
import com.muhikira.mapstruct.hrms.domain.Employee;
import com.muhikira.mapstruct.hrms.domain.enums.EmploymentStatus;
import com.muhikira.mapstruct.hrms.domain.enums.Gender;
import com.muhikira.mapstruct.hrms.dto.EmployeeDto;

class EmployeeMapperTest {

    private final EmployeeMapper mapper = new EmployeeMapperImpl(new AddressMapperImpl(), new GenderMapperImpl());

    @Test
    void mapsNestedObjectsAndEnumWithoutRecursingIntoDepartmentEmployees() {
        Employee employee = sampleEmployee();

        EmployeeDto dto = mapper.toDto(employee);

        assertEquals("Ada", dto.getFirstName());
        assertEquals("London", dto.getAddress().getCity());
        assertEquals("Engineering", dto.getDepartment().getName());
        assertNull(dto.getDepartment().getEmployees());
    }

    @Test
    void inheritedInverseConfigurationMapsDtoBackToEntity() {
        EmployeeDto dto = mapper.toDto(sampleEmployee());

        Employee employee = mapper.toEntity(dto);

        assertEquals(dto.getFirstName(), employee.getFirstName());
        assertEquals(dto.getAddress().getCity(), employee.getAddress().getCity());
        assertEquals(Gender.FEMALE, employee.getGender());
    }

    @Test
    void updatesExistingEntityInPlaceViaMappingTarget() {
        Employee employee = sampleEmployee();
        EmployeeDto dto = mapper.toDto(employee);
        dto.setFirstName("Grace");

        mapper.updateEmployeeFromDto(dto, employee);

        assertEquals("Grace", employee.getFirstName());
        assertEquals("Lovelace", employee.getLastName());
    }

    private Employee sampleEmployee() {
        return Employee.builder()
                .id(1L)
                .firstName("Ada")
                .lastName("Lovelace")
                .dateOfBirth(LocalDate.of(1990, 1, 1))
                .gender(Gender.FEMALE)
                .email("ada@hrms.io")
                .phone("123")
                .address(Address.builder().city("London").country("UK").build())
                .department(Department.builder().id(10L).name("Engineering").code("ENG").build())
                .salary(new BigDecimal("5000"))
                .status(EmploymentStatus.ACTIVE)
                .hireDate(LocalDate.of(2020, 1, 1))
                .build();
    }
}
