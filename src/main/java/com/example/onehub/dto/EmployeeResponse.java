package com.example.onehub.dto;


import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeResponse {
    private Long employeeNo;
    private String title;
    private String firstname;
    private String surname;
    private String email;
}