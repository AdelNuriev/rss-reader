package com.example.rssreader.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = EqualsPasswordValidator.class)
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE})
public @interface EqualsPasswords {
    String message() default "Пароли не совпадают";

    String password();
    String passwordRepeat();

    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
