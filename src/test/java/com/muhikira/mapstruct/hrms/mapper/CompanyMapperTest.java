package com.muhikira.mapstruct.hrms.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.muhikira.mapstruct.hrms.domain.Company;
import com.muhikira.mapstruct.hrms.domain.Department;
import com.muhikira.mapstruct.hrms.domain.Employee;
import com.muhikira.mapstruct.hrms.domain.enums.EmploymentStatus;
import com.muhikira.mapstruct.hrms.domain.enums.Gender;
import com.muhikira.mapstruct.hrms.dto.CompanyDto;

class CompanyMapperTest {

    private final EmployeeMapper employeeMapper = new EmployeeMapperImpl(new AddressMapperImpl(), new GenderMapperImpl());
    private final DepartmentMapper departmentMapper = new DepartmentMapperImpl(employeeMapper);
    private final CompanyMapper mapper = new CompanyMapperImpl(departmentMapper);

    @Test
    void mapsNestedDepartmentsAndTheirEmployees() {
        Employee employee = Employee.builder()
                .id(1L)
                .firstName("Grace")
                .lastName("Hopper")
                .gender(Gender.FEMALE)
                .status(EmploymentStatus.ACTIVE)
                .build();
        Department department = Department.builder()
                .id(1L)
                .name("Sales")
                .employees(List.of(employee))
                .build();
        Company company = Company.builder()
                .id(1L)
                .name("Acme")
                .departments(List.of(department))
                .build();

        CompanyDto dto = mapper.toDto(company);

        assertEquals(1, dto.getDepartments().size());
        assertEquals(1, dto.getDepartments().get(0).getEmployees().size());
        assertEquals("Grace", dto.getDepartments().get(0).getEmployees().get(0).getFirstName());
    }
}
