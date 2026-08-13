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

    AddressDto toDto(Address address);

    Address toEntity(AddressDto addressDto);
}
