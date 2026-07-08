package com.mark.learning.week3;

import com.mark.UserValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import com.mark.UserValidator.ValidationResult;
import org.junit.jupiter.api.Nested;

import static org.assertj.core.api.Assertions.assertThat;

class NestedUserValidatorTest {

    private UserValidator userValidator;

    @BeforeEach
    void setUp() {
        userValidator = new UserValidator();
    }

    @Nested
    class EmailValidationTests {

        // --- Positive tests ---
        /*
         Commented out: covered by shouldAcceptValidEmailAddresses parameterized test ("mark@example.com" is the first value)
            @Test
            void shouldAcceptValidEmailAddress() {
                boolean result = userValidator.isValidEmail("mark@example.com");

                assertThat(result).isTrue();
            }
        */

        // --- Negative tests ---
        /*
         Commented out: covered by shouldRejectInvalidEmailAddresses parameterized test ("markexample.com" is the first value)
            @Test
            void shouldRejectEmailAddressWithoutAtSymbol() {
                boolean result = userValidator.isValidEmail("markexample.com");

                assertThat(result).isFalse();
            }
        */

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

        // --- Parameterized tests ---
        @ParameterizedTest
        @DisplayName("A correctly formatted email address should be accepted")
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
        @DisplayName("A badly formatted email address should be rejected")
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
        @DisplayName("A null or empty email address should be rejected")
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
    }

    @Nested
    class PasswordValidationTests {

        // --- Positive tests ---
        @Test
        @DisplayName("A valid password should be accepted")
        void shouldAcceptValidPassword() {
            boolean result = userValidator.isValidPassword("Password123");

            assertThat(result).isTrue();
        }

        // --- Negative tests ---
        @Test
        @DisplayName("A password that is too short should be rejected")
        void shouldRejectPasswordWhenLessThanMinimumLength() {
            boolean result = userValidator.isValidPassword("Pass1");

            assertThat(result).isFalse();
        }

        // --- Boundary tests ---
        @Test
        @DisplayName("A password of 7 characters should be rejected - one below the minimum")
        void shouldRejectPasswordWhenSevenCharactersLong() {
            boolean result = userValidator.isValidPassword("Pass123");

            assertThat(result).isFalse();
        }

        @Test
        @DisplayName("A password of exactly 8 characters should be accepted - the minimum allowed")
        void shouldAcceptPasswordWhenEightCharactersLong() {
            boolean result = userValidator.isValidPassword("Pass1234");

            assertThat(result).isTrue();
        }

        // --- Edge case tests ---
        @Test
        @DisplayName("A null password should be rejected")
        void shouldRejectNullPassword(){
            boolean result = userValidator.isValidPassword(null);

            assertThat(result).isFalse();
        }

        @Test
        @DisplayName("An empty password should be rejected")
        void shouldRejectEmptyPassword(){
            String password = "";
            boolean result = userValidator.isValidPassword(password);

            assertThat(result).isFalse();
        }

        @Test
        @DisplayName("A password containing only spaces should be rejected")
        void shouldRejectBlankPassword() {
            String password = " ";
            boolean result = userValidator.isValidPassword(password);

            assertThat(result).isFalse();
        }

        // --- Negative tests with error messages ---
        @Test
        @DisplayName("Leaving the password empty should show 'Password is required'")
        void shouldReturnErrorWhenPasswordIsNull() {
            String password = null;
            String result = userValidator.getPasswordValidationError(password);

            assertThat(result).isEqualTo("Password is required");
        }

        @Test
        @DisplayName("A password of only spaces should show 'Password is required'")
        void shouldReturnErrorWhenPasswordIsBlank() {
            String password = " ";
            String result = userValidator.getPasswordValidationError(password);

            assertThat(result).isEqualTo("Password is required");
        }

        @Test
        @DisplayName("A password that is too short should show 'Password must be at least 8 characters'")
        void shouldReturnErrorWhenPasswordIsTooShort(){
            String password = "Pass1";
            String result = userValidator.getPasswordValidationError(password);

            assertThat(result).isEqualTo("Password must be at least 8 characters");
        }

        @Test
        @DisplayName("A password with no uppercase letter should show 'Password must contain an uppercase letter'")
        void shouldReturnErrorWhenPasswordHasNoUppercaseLetter(){
            String password = "password1";
            String result = userValidator.getPasswordValidationError(password);

            assertThat(result).isEqualTo("Password must contain an uppercase letter");
        }

        @Test
        @DisplayName("A password with no lowercase letter should show 'Password must contain a lowercase letter'")
        void shouldReturnErrorWhenPasswordHasNoLowercaseLetter(){
            String password = "PASSWORD1";
            String result = userValidator.getPasswordValidationError(password);

            assertThat(result).isEqualTo("Password must contain a lowercase letter");
        }

        @Test
        @DisplayName("A password with no number should show 'Password must contain a number'")
        void shouldReturnErrorWhenPasswordHasNoNumber(){
            String password = "Password";
            String result = userValidator.getPasswordValidationError(password);

            assertThat(result).isEqualTo("Password must contain a number");
        }

        @Test
        @DisplayName("A valid password should show no error message")
        void shouldReturnNoErrorWhenPasswordIsValid() {
            String password = "Password1";
            String result = userValidator.getPasswordValidationError(password);

            assertThat(result).isEmpty();
        }

        // --- Grouped assertions ---
        @Test
        @DisplayName("A password that is too short should fail validation and return an error message")
        void shouldReturnInvalidResultWhenPasswordIsTooShort() {
            // Arrange
            String password = "Pass1";

            // Act
            ValidationResult result = userValidator.validatePassword(password);

            // Assert
            assertThat(result).satisfies(r -> {
                assertThat(r.valid).isFalse();
                assertThat(r.errorMessage).isEqualTo("Password must be at least 8 characters");
            });
        }

        @Test
        @DisplayName("A valid password should pass validation with no error message")
        void shouldReturnValidResultWhenPasswordIsValid() {
            // Arrange
            String password = "Password1";

            // Act
            ValidationResult result = userValidator.validatePassword(password);

            // Assert
            assertThat(result).satisfies(r -> {
                assertThat(r.valid).isTrue();
                assertThat(r.errorMessage).isEmpty();
            });
        }
    }

    @Nested
    class BalanceValidationTests {

        // --- Negative tests ---
        @Test
        @DisplayName("A purchase should be declined when the balance is too low")
        void shouldReturnFalseWhenBalanceIsInsufficient() {
            boolean result = userValidator.hasSufficientBalance(50.0, 100.0);

            assertThat(result).isFalse();
        }

        // --- Boundary tests ---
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
        @DisplayName("A purchase should be declined when the balance is just one cent short")
        void shouldReturnFalseWhenBalanceIsOneCentLessThanPurchaseAmount() {
            boolean result = userValidator.hasSufficientBalance(99.99, 100.00);

            assertThat(result).isFalse();
        }

        // --- Parameterized tests ---
        @ParameterizedTest
        @DisplayName("Balance check should correctly allow or decline a purchase")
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
}
