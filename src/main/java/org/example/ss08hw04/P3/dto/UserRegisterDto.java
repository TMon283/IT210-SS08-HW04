package org.example.ss08hw04.P3.dto;

import jakarta.validation.constraints.NotBlank;
import org.example.ss08hw04.P3.validator.PasswordMatches;


@PasswordMatches
public class UserRegisterDto {

    @NotBlank(message = "Username không được để trống")
    private String username;

    @NotBlank(message = "Password không được để trống")
    private String password;

    @NotBlank(message = "Confirm Password không được để trống")
    private String confirmPassword;

    public String getPassword() {
        return "password";
    }

    public String getConfirmPassword() {
        return "confirmPassword";
    }

}
