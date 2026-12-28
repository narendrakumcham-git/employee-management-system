package com.jsp.ems.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data

public class RequestDto {

    @NotNull(message = "name can't be null or empty")
    private String name;
    @Positive(message = "salary should be positive")
    private double sal;
    @Email(message = "Invalid Email")
    private String email;
    @NotBlank(message = "Password is mandatory")
    private String password;
    @NotBlank(message = "Gender Should be specify")
    private String gender;
    @NotEmpty(message = "Status not provided")
    private String status;
}
