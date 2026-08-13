/*
 * Brief: DTO representing a leave request for API consumption.
 * Notes: durationDays is filled by decorator logic after base mapping.
 */
package com.muhikira.mapstruct.hrms.dto;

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
public class LeaveRequestDto {
    private Long id;
    private String employeeFullName;
    private LocalDate startDate;
    private LocalDate endDate;
    private LeaveStatus status;
    private String reason;
    private long durationDays;
}
