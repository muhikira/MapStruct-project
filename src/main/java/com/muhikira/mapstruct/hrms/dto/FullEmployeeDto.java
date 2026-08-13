/*
 * Brief: FullEmployee DTO combines employee attributes with contact info.
 * Notes: Used to show merged data from multiple sources for convenience.
 */
package com.muhikira.mapstruct.hrms.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FullEmployeeDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String emergencyContact;
}
