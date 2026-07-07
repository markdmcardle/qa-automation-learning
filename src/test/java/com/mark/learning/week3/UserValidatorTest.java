package com.mark.learning.week3;

import com.mark.UserValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;

import static org.assertj.core.api.Assertions.assertThat;

class UserValidatorTest {

    private UserValidator userValidator;

    @BeforeEach
    void setUp() {
        userValidator = new UserValidator();

    }

    // --- Positive tests ---
    /*
     Commented out: covered by shouldAcceptValidEmailAddresses parameterized test ("mark@example.com" is the first value)
        @Test
        void shouldAcceptValidEmailAddress() {
            boolean result = userValidator.isValidEmail("mark@example.com");

            assertThat(result).isTrue();
        }
    */

    @Test
    void shouldAcceptValidPassword() {
        boolean result = userValidator.isValidPassword("Password123");

        assertThat(result).isTrue();
    }

    // --- Negative tests ---
    /*
     Commented out: covered by shouldRejectInvalidEmailAddresses parameterized test ("markexample.com" is the first value)
        @Test
        void shouldRejectEmailAddressWithoutAtSymbol() {
            boolean result = userValidator.isValidEmail("markexample.com");

            assertThat(result).isFalse();
        }
    */

    @Test
    void shouldRejectPasswordWhenLessThanMinimumLength() {
        boolean result = userValidator.isValidPassword("Pass1");

        assertThat(result).isFalse();
    }

    @Test
    void shouldReturnFalseWhenBalanceIsInsufficient() {
        boolean result = userValidator.hasSufficientBalance(50.0, 100.0);

        assertThat(result).isFalse();
    }

    // --- Boundary tests ---
    @Test
    void shouldRejectPasswordWhenSevenCharactersLong() {
        boolean result = userValidator.isValidPassword("Pass123");

        assertThat(result).isFalse();
    }

    @Test
    void shouldAcceptPasswordWhenEightCharactersLong() {
        boolean result = userValidator.isValidPassword("Pass1234");

        assertThat(result).isTrue();
    }

    /*
     Commented out: covered by shouldValidateWhetherBalanceIsSufficient parameterized test (row: 100.00, 50.00, true)
        @Test
        void shouldReturnTrueWhenBalanceIsSufficient() {
            boolean result = userValidator.hasSufficientBalance(100.0, 50.0);

            assertThat(result).isTrue();
        }
    */

    /*
     Commented out: covered by shouldValidateWhetherBalanceIsSufficient parameterized test (row: 100.00, 100.00, true)
        @Test
        void shouldReturnTrueWhenBalanceEqualsPurchaseAmount() {
            boolean result = userValidator.hasSufficientBalance(100.00, 100.00);

            assertThat(result).isTrue();
        }
    */

    @Test
    void shouldReturnFalseWhenBalanceIsOneCentLessThanPurchaseAmount() {
        boolean result = userValidator.hasSufficientBalance(99.99, 100.00);

        assertThat(result).isFalse();
    }

    // --- Edge case tests ---
    /*
     Commented out: covered by shouldRejectNullAndEmptyEmailAddresses parameterized test (@NullAndEmptySource injects null)
        @Test
        void shouldRejectNullEmailAddress() {
            boolean result = userValidator.isValidEmail(null);

            assertThat(result).isFalse();
        }
     Commented out: covered by shouldRejectNullAndEmptyEmailAddresses parameterized test (@NullAndEmptySource injects "")
        @Test
        void shouldRejectEmptyEmailAddress() {
            String email = "";
            boolean result = userValidator.isValidEmail(email);

            assertThat(result).isFalse();
        }
     Commented out: covered by shouldRejectNullAndEmptyEmailAddresses parameterized test (" " is in the @ValueSource)
        @Test
        void shouldRejectBlankEmailAddress(){
            String email = " ";
            boolean result = userValidator.isValidEmail(email);

            assertThat(result).isFalse();
        }
    */

    @Test
    void shouldRejectNullPassword(){
        boolean result = userValidator.isValidPassword(null);

        assertThat(result).isFalse();
    }

    @Test
    void shouldRejectEmptyPassword(){
        String password = "";
        boolean result = userValidator.isValidPassword(password);

        assertThat(result).isFalse();
    }

    @Test
    void shouldRejectBlankPassword() {
        String password = " ";
        boolean result = userValidator.isValidPassword(password);

        assertThat(result).isFalse();
    }

    // --- Parameterized tests ---
    @ParameterizedTest
    @ValueSource(strings = {
            "mark@example.com",
            "test.user@gmail.com",
            "qa_engineer@company.com"
    })
    void shouldAcceptValidEmailAddresses(String email) {
        boolean result = userValidator.isValidEmail(email);

        assertThat(result).isTrue();
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "markexample.com",
            "mark@",
            "@example",
            "mark@example"
    })
    void shouldRejectInvalidEmailAddresses(String email) {
        boolean result = userValidator.isValidEmail(email);

        assertThat(result).isFalse();
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {
            "null",
            "",
            " "
    })
    void shouldRejectNullAndEmptyEmailAddresses(String email) {
        boolean result = userValidator.isValidEmail(email);

        assertThat(result).isFalse();
    }

    @ParameterizedTest
    @CsvSource({
            "100.00, 50.00, true",
            "100.00, 100.00, true",
            "49.99, 50.00, false",
            "0.00, 1.00, false"
    })
    void shouldValidateWhetherBalanceIsSufficient(double balance, double purchaseAmount, boolean expectedResult) {
        boolean result = userValidator.hasSufficientBalance(balance, purchaseAmount);

        assertThat(result).isEqualTo(expectedResult);
    }
}
