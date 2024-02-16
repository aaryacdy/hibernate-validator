package com.arya.hibernatevalidator.validator;

import com.arya.hibernatevalidator.annotation.UniqueEmail;
import com.arya.hibernatevalidator.service.UserService;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UniqueEmailValidator implements ConstraintValidator<UniqueEmail, String> {

    private final UserService userService;

    @Override
    public boolean isValid(String email, ConstraintValidatorContext context) {
        if (userService == null) {
            throw new IllegalStateException("UserRepository dependency not provided to UniqueEmailValidator");
        }
        return !emailAlreadyExistsInDatabase(email);

//        return false;
    }

    @Override
    public void initialize(UniqueEmail constraintAnnotation) {
        // Initialize method, not used in this example
    }

    // Dummy method to simulate checking if the email already exists in the database
    private boolean emailAlreadyExistsInDatabase(String email) {
        return userService.isEmailUnique(email); // Replace with actual logic to check if email exists

//        return false;
    }
}
