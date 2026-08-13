/*
 * Brief: Simple mapper converting Address domain objects to DTOs and back.
 * Notes: No special handling needed; MapStruct does the heavy lifting.
 */
package com.muhikira.mapstruct.hrms.mapper;

import org.mapstruct.Mapper;

import com.muhikira.mapstruct.hrms.domain.Address;
import com.muhikira.mapstruct.hrms.dto.AddressDto;
import com.muhikira.mapstruct.hrms.mapper.config.CentralMapperConfig;

@Mapper(config = CentralMapperConfig.class)
public interface AddressMapper {

    // Brief: Convert domain Address to AddressDto for outward-facing APIs.
    AddressDto toDto(Address address);

    // Brief: Convert an AddressDto back into the domain Address entity.
    Address toEntity(AddressDto addressDto);
}
