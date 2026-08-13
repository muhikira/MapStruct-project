package com.muhikira.mapstruct.hrms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.muhikira.mapstruct.hrms.domain.Department;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
