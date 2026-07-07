package com.mark.learning.week2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class EmailValidatorTest {
    private EmailValidator emailValidator;

    @BeforeEach
    void setUp() {
        emailValidator = new EmailValidator();
    }

    @Test
    void shouldReturnTrueWhenEmailIsValid() {
        boolean result = emailValidator.isValidEmail("mark@example.com");

        assertThat(result).isTrue();
    }

    @Test
    void shouldReturnFalseWhenEmailIsMissingAtSymbol() {
        boolean result = emailValidator.isValidEmail("mark.example.com");

        assertThat(result).isFalse();
    }

    @Test
    void shouldReturnFalseWhenEmailIsMissingDot() {
        boolean result = emailValidator.isValidEmail("mark@examplecom");

        assertThat(result).isFalse();
    }

    @Test
    void shouldReturnFalseWhenEmailIsNull() {
        boolean result = emailValidator.isValidEmail(null);

        assertThat(result).isFalse();
    }

    @Test
    void shouldReturnFalseWhenEmailIsEmpty() {
        boolean result = emailValidator.isValidEmail("");

        assertThat(result).isFalse();
    }
}