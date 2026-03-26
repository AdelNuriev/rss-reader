package com.example.rssreader.dto;

import com.example.rssreader.validation.EqualsPasswords;
import com.example.rssreader.validation.PasswordContainsSpecialSymbols;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import java.time.LocalDate;

@Data
@EqualsPasswords(password = "password", passwordRepeat = "passwordRepeat")
public class SignUpForm {
    @Size(max = 20, message = "Слишком длинный логин (максимум 20 символов)")
    @NotBlank(message = "Empty login")
    private String login;
    @Email(message = "Incorrect email")
    @NotBlank(message = "Empty email")
    private String email;
    @Size(min = 8, message = "Слишком короткий пароль (минимум 8 символов)")
    @PasswordContainsSpecialSymbols()
    @NotBlank(message = "Empty password")
    private String password;
    @NotBlank(message = "Empty password repeat")
    private String passwordRepeat;
    private LocalDate birthDate;
}