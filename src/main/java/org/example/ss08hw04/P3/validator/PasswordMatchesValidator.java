package org.example.ss08hw04.P3.validator;


import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.ss08hw04.P3.dto.UserRegisterDto;

public class PasswordMatchesValidator implements ConstraintValidator<PasswordMatches, UserRegisterDto> {

    @Override
    public boolean isValid(UserRegisterDto dto, ConstraintValidatorContext context) {
        if (dto == null) {
            return true;
        }
        String password = dto.getPassword();
        String confirmPassword = dto.getConfirmPassword();

        if (password == null || confirmPassword == null) {
            return false;
        }
        return password.equals(confirmPassword);
    }
}
