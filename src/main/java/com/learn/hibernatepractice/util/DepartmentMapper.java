package com.learn.hibernatepractice.util;


import com.learn.hibernatepractice.dto.department.DepartmentRequest;
import com.learn.hibernatepractice.dto.department.DepartmentResponse;
import com.learn.hibernatepractice.entity.Department;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DepartmentMapper {

    Department toEntity(DepartmentRequest request);

    DepartmentResponse toResponse(Department department);
}
