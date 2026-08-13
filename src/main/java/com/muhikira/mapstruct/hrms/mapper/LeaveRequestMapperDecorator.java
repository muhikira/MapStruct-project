/*
 * Brief: Decorator that computes derived properties (e.g., durationDays) after
 * the base MapStruct-generated mapping is applied.
 */
package com.muhikira.mapstruct.hrms.mapper;

import java.time.temporal.ChronoUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

import com.muhikira.mapstruct.hrms.domain.LeaveRequest;
import com.muhikira.mapstruct.hrms.dto.LeaveRequestDto;

/**
 * Spring wires {@link #delegate} by field injection: MapStruct generates the plain
 * base mapping logic as a bean qualified "delegate", and this decorator (subclassed
 * by a MapStruct-generated {@code @Primary} bean) gets it autowired.
 * The no-arg constructor keeps that generated subclass compiling; the second
 * constructor exists purely so tests can new this up without a Spring context.
 */
public abstract class LeaveRequestMapperDecorator implements LeaveRequestMapper {

    @Autowired
    @Qualifier("delegate")
    private LeaveRequestMapper delegate;

    protected LeaveRequestMapperDecorator() {
    }

    protected LeaveRequestMapperDecorator(LeaveRequestMapper delegate) {
        this.delegate = delegate;
    }

    @Override
    // Brief: Decorates base mapping with derived fields (e.g., compute durationDays).
    public LeaveRequestDto toDto(LeaveRequest leaveRequest) {
        LeaveRequestDto dto = delegate.toDto(leaveRequest);
        if (dto != null && leaveRequest != null
                && leaveRequest.getStartDate() != null && leaveRequest.getEndDate() != null) {
            dto.setDurationDays(ChronoUnit.DAYS.between(leaveRequest.getStartDate(), leaveRequest.getEndDate()) + 1);
        }
        return dto;
    }
}
