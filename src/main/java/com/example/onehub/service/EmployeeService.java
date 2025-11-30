package com.example.onehub.service;


import com.example.onehub.dto.CreateEmployeeRequest;
import com.example.onehub.dto.EmployeeResponse;
import com.example.onehub.entity.Employee;
import com.example.onehub.mapper.EmployeeMapper;
import com.example.onehub.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository repo;
    private final EmployeeMapper mapper;


    public EmployeeResponse create(CreateEmployeeRequest req) {
        if (repo.existsByEmail(req.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        Employee employee = mapper.toEntity(req);

        return mapper.toResponse(repo.save(employee));
    }
}