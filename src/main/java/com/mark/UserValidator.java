package com.mark;

public class UserValidator {

    public boolean isValidEmail(String email) {
        if (email == null || email.isBlank()) {
            return false;
        }

        int atIndex = email.indexOf("@");

        return atIndex > 0
                && atIndex < email.length() - 1
                && email.contains(".");
    }

    public boolean isValidPassword(String password) {
        if (password == null || password.isBlank()) {
            return false;
        }

        boolean hasMinimumLength = password.length() >= 8;
        boolean hasUppercase = password.chars().anyMatch(Character::isUpperCase);
        boolean hasLowercase = password.chars().anyMatch(Character::isLowerCase);
        boolean hasNumber = password.chars().anyMatch(Character::isDigit);

        return hasMinimumLength && hasUppercase && hasLowercase && hasNumber;
    }

    public boolean hasSufficientBalance(double balance, double purchaseAmount) {
        return balance >= purchaseAmount;
    }

    public ValidationResult validatePassword(String password) {
        String error = getPasswordValidationError(password);
        return new ValidationResult(error.isEmpty(), error);
    }

    public static class ValidationResult {
        public final boolean valid;
        public final String errorMessage;

        public ValidationResult(boolean valid, String errorMessage) {
            this.valid = valid;
            this.errorMessage = errorMessage;
        }
    }

    public String getPasswordValidationError(String password) {
        if (password == null || password.isBlank()) {
            return "Password is required";
        }
        if (password.length() < 8) {
            return "Password must be at least 8 characters";
        }
        if (password.chars().noneMatch(Character::isUpperCase)) {
            return "Password must contain an uppercase letter";
        }
        if (password.chars().noneMatch(Character::isLowerCase)) {
            return "Password must contain a lowercase letter";
        }
        if (password.chars().noneMatch(Character::isDigit)) {
            return "Password must contain a number";
        }
        return "";
    }
}
