package com.example.spring_board.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class PasswordForm {
    @NotBlank
    private String old;
    @Size(min = 8)
    @NotBlank
    private String password;
    @Size(min = 8)
    @NotBlank
    private String passwordConfirm;
}
