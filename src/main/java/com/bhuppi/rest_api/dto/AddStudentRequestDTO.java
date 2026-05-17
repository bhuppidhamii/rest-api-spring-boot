package com.bhuppi.rest_api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class AddStudentRequestDTO {
    @NotBlank(message = "Name is required")
    @Size(min = 3, max = 10, message = "Name should be of length 3-10 characters")
    private String name;

    @Email
    @NotBlank(message = "Email is required")
    private String email;

}