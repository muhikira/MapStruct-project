/*
 * Brief: Domain model for a leave request, holding dates, status, and reason.
 */
package com.muhikira.mapstruct.hrms.domain;

import java.time.LocalDate;

import com.muhikira.mapstruct.hrms.domain.enums.LeaveStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LeaveRequest {
    private Long id;
    private Employee employee;
    private LocalDate startDate;
    private LocalDate endDate;
    private LeaveStatus status;
    private String reason;
}
