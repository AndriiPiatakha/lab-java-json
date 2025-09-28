package com.itbulls.learnit.jsonlab.service;


import java.util.regex.Pattern;

import com.itbulls.learnit.jsonlab.model.User;

/**
 * Validates user records.
 * Rules:
 *  - age >= 18
 *  - email matches simple regex
 */
public class UserValidator {

    private static final Pattern EMAIL =
            Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    public boolean isValid(User u) {
        if (u == null) return false;
        if (u.getAge() < 18) return false;
        String email = u.getEmail();
        if (email == null || email.isBlank()) return false;
        return EMAIL.matcher(email).matches();
    }
}
