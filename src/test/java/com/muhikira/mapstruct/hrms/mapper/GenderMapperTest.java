package com.muhikira.mapstruct.hrms.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.muhikira.mapstruct.hrms.domain.enums.Gender;
import com.muhikira.mapstruct.hrms.dto.enums.GenderDto;

class GenderMapperTest {

    private final GenderMapper mapper = new GenderMapperImpl();

    @Test
    void mapsExplicitlyConfiguredConstants() {
        assertEquals(GenderDto.M, mapper.toDto(Gender.MALE));
        assertEquals(GenderDto.F, mapper.toDto(Gender.FEMALE));
    }

    @Test
    void mapsAnyRemainingConstantToDefault() {
        assertEquals(GenderDto.U, mapper.toDto(Gender.OTHER));
    }

    @Test
    void mapsBackToEntityEnum() {
        assertEquals(Gender.MALE, mapper.toEntity(GenderDto.M));
        assertEquals(Gender.OTHER, mapper.toEntity(GenderDto.U));
    }
}
