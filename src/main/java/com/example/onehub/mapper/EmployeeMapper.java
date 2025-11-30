package com.example.onehub.mapper;

import com.example.onehub.dto.CreateEmployeeRequest;
import com.example.onehub.dto.EmployeeResponse;
import com.example.onehub.entity.Employee;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", unmappedTargetPolicy = org.mapstruct.ReportingPolicy.IGNORE)
public interface EmployeeMapper {
    Employee toEntity(CreateEmployeeRequest req);
    EmployeeResponse toResponse(Employee employee);
}