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

    // A conservative, readable email check for the lab.
    // NOTE: For production, you might want a library or stronger validation.
    private static final Pattern EMAIL =
            Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    /**
     * Returns true if the given user passes all checks.
     */
    public boolean isValid(User u) {
        // TODO: implement age >= 18 and email regex checks
        return false;
    }
}
