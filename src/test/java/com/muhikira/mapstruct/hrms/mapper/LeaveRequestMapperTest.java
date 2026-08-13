package com.muhikira.mapstruct.hrms.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import com.muhikira.mapstruct.hrms.domain.Employee;
import com.muhikira.mapstruct.hrms.domain.LeaveRequest;
import com.muhikira.mapstruct.hrms.domain.enums.LeaveStatus;
import com.muhikira.mapstruct.hrms.dto.LeaveRequestDto;

class LeaveRequestMapperTest {

    // LeaveRequestMapperImpl_ is MapStruct's plain base-mapping bean (qualifier "delegate");
    // LeaveRequestMapperImpl is the Spring wrapper that extends the decorator and relies on
    // field injection, so it can't be `new`'d standalone outside a Spring context.
    private final LeaveRequestMapper delegate = new LeaveRequestMapperImpl_();
    private final LeaveRequestMapper mapper = new LeaveRequestMapperDecorator(delegate) {
    };

    @Test
    void decoratorComputesDurationDaysAfterBaseMapping() {
        Employee employee = Employee.builder().firstName("Ada").lastName("Lovelace").build();
        LeaveRequest leaveRequest = LeaveRequest.builder()
                .id(1L)
                .employee(employee)
                .startDate(LocalDate.of(2026, 1, 1))
                .endDate(LocalDate.of(2026, 1, 5))
                .status(LeaveStatus.APPROVED)
                .reason("Vacation")
                .build();

        LeaveRequestDto dto = mapper.toDto(leaveRequest);

        assertEquals("Ada Lovelace", dto.getEmployeeFullName());
        assertEquals(5, dto.getDurationDays());
    }
}
