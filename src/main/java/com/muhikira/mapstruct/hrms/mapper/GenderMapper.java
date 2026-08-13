/*
 * Brief: Converts domain Gender enum to compact DTO codes (M/F/U) and back.
 * Purpose: Keep enum mapping explicit and easy to reason about.
 */
package com.muhikira.mapstruct.hrms.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ValueMapping;

import com.muhikira.mapstruct.hrms.domain.enums.Gender;
import com.muhikira.mapstruct.hrms.dto.enums.GenderDto;
import com.muhikira.mapstruct.hrms.mapper.config.CentralMapperConfig;

@Mapper(config = CentralMapperConfig.class)
public interface GenderMapper {

    @ValueMapping(source = "MALE", target = "M")
    @ValueMapping(source = "FEMALE", target = "F")
    @ValueMapping(source = MappingConstants.ANY_REMAINING, target = "U")
    // Brief: Map domain Gender enum to the compact DTO code.
    GenderDto toDto(Gender gender);

    @ValueMapping(source = "M", target = "MALE")
    @ValueMapping(source = "F", target = "FEMALE")
    @ValueMapping(source = MappingConstants.ANY_REMAINING, target = "OTHER")
    // Brief: Map compact DTO gender code back to domain Gender enum.
    Gender toEntity(GenderDto genderDto);
}
