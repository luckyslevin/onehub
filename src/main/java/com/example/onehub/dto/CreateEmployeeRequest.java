package com.example.onehub.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateEmployeeRequest {

    @NotBlank
    private String title;

    @NotBlank
    private String firstname;

    @NotBlank
    private String surname;

    @NotNull
    private LocalDate dob;

    @NotBlank
    private String gender;

    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String address;
}