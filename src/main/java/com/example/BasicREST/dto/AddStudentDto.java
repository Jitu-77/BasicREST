package com.example.BasicREST.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddStudentDto {
    @NotBlank(message = "name is required")
    @Size(min=3,max=30,message="Name should be greater than 3 chars")
    private String name;
    @Email
    @NotBlank(message = "Email is required")
    private String email;
}
