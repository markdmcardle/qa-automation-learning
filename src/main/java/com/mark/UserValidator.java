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
}
