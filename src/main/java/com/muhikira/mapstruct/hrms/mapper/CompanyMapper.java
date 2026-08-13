/*
 * Brief: Mapper for Company <-> CompanyDto, composing DepartmentMapper for lists.
 * Purpose: Keep company<->DTO mapping straightforward and delegated.
 */
package com.muhikira.mapstruct.hrms.mapper;

import org.mapstruct.Mapper;

import com.muhikira.mapstruct.hrms.domain.Company;
import com.muhikira.mapstruct.hrms.dto.CompanyDto;
import com.muhikira.mapstruct.hrms.mapper.config.CentralMapperConfig;

/**
 * Demonstrates mapping a collection-of-collections: {@code Company.departments}
 * (a list) each containing their own {@code employees} list, resolved by
 * composing {@link DepartmentMapper}.
 */
@Mapper(config = CentralMapperConfig.class, uses = {DepartmentMapper.class})
public interface CompanyMapper {

    // Brief: Convert a Company entity to a DTO, delegating department mapping.
    CompanyDto toDto(Company company);

    // Brief: Convert a CompanyDto back into the domain Company object.
    Company toEntity(CompanyDto companyDto);
}
