package com.example.store.dtos;

import com.example.store.validations.LowerCase;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.mapstruct.Mapping;

@Data
public class RegisterUserRequest {
    @NotBlank(message = "Name is required")
    @Size(max = 255, message = "Name must be less than 255 characters")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    @LowerCase(message = "Email must be in lowercase")
    private String email;

    @NotBlank(message = "password is required")
    @Size(min = 6, max = 25, message = "password should be between 6 to 25 characters")
    private String password;

}

