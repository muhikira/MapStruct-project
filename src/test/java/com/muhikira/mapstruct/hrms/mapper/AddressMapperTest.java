package com.muhikira.mapstruct.hrms.mapper;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.muhikira.mapstruct.hrms.domain.Address;
import com.muhikira.mapstruct.hrms.dto.AddressDto;

class AddressMapperTest {

    private final AddressMapper mapper = new AddressMapperImpl();

    @Test
    void mapsEntityToDto() {
        Address address = Address.builder()
                .street("12 Kampala Rd")
                .city("Kampala")
                .state("Central")
                .zipCode("256")
                .country("Uganda")
                .build();

        AddressDto dto = mapper.toDto(address);

        assertEquals(address.getStreet(), dto.getStreet());
        assertEquals(address.getCity(), dto.getCity());
        assertEquals(address.getCountry(), dto.getCountry());
    }

    @Test
    void mapsDtoBackToEntity() {
        AddressDto dto = AddressDto.builder().street("5th Ave").city("NYC").country("USA").build();

        Address address = mapper.toEntity(dto);

        assertEquals(dto.getStreet(), address.getStreet());
        assertEquals(dto.getCity(), address.getCity());
    }
}
