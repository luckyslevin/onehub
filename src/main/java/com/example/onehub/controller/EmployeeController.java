package com.example.onehub.controller;

import com.example.onehub.dto.CreateEmployeeRequest;
import com.example.onehub.dto.EmployeeResponse;
import com.example.onehub.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService service;


    @PostMapping
    public EmployeeResponse post(@Valid @RequestBody CreateEmployeeRequest request) {
        return service.create(request);
    }
}