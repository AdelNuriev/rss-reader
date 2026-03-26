package com.example.rssreader.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordContainsSpecialSymbolsValidator implements ConstraintValidator<PasswordContainsSpecialSymbols, String> {

    private String allowedSymbols;

    @Override
    public void initialize(PasswordContainsSpecialSymbols constraintAnnotation) {
        allowedSymbols = constraintAnnotation.allowedSymbols();
    }

    @Override
    public boolean isValid(String o, ConstraintValidatorContext constraintValidatorContext) {
        return allowedSymbols.contains(o);
    }
}
