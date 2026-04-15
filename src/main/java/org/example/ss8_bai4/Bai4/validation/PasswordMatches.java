package org.example.ss8_bai4.Bai4.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = PasswordMatchesValidator.class)
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface PasswordMatches {
    String message() default "Password và ConfirmPassword không khớp";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}