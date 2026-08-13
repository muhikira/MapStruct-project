/*
 * Brief: DTO representation of Address; mirrors domain fields for easy mapping.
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
public class AddressDto {
    private String street;
    private String city;
    private String state;
    private String zipCode;
    private String country;
}
