package com.muhikira.mapstruct.hrms.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.muhikira.mapstruct.hrms.domain.Department;
import com.muhikira.mapstruct.hrms.domain.Employee;
import com.muhikira.mapstruct.hrms.domain.enums.EmploymentStatus;
import com.muhikira.mapstruct.hrms.domain.enums.Gender;
import com.muhikira.mapstruct.hrms.dto.DepartmentDto;

class DepartmentMapperTest {

    private final EmployeeMapper employeeMapper = new EmployeeMapperImpl(new AddressMapperImpl(), new GenderMapperImpl());
    private final DepartmentMapper mapper = new DepartmentMapperImpl(employeeMapper);

    @Test
    void mapsEmployeeListInsideDepartment() {
        Employee employee = Employee.builder()
                .id(1L)
                .firstName("Ada")
                .lastName("Lovelace")
                .gender(Gender.FEMALE)
                .status(EmploymentStatus.ACTIVE)
                .build();
        Department department = Department.builder()
                .id(5L)
                .name("Engineering")
                .code("ENG")
                .employees(List.of(employee))
                .build();

        DepartmentDto dto = mapper.toDto(department);

        assertEquals(1, dto.getEmployees().size());
        assertEquals("Ada", dto.getEmployees().get(0).getFirstName());
    }
}
