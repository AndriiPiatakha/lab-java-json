package com.itbulls.learnit.jsonlab.service;


import java.nio.file.Path;
import java.util.List;

import com.itbulls.learnit.jsonlab.model.User;

/**
 * Contract for a JSON processing pipeline used in the lab.
 */
public interface JsonProcessor {
    List<User> readUsers(Path input) throws Exception;

    /**
     * Split users into valid/invalid lists.
     */
    ValidationSplit splitValidInvalid(List<User> users);

    void writeUsers(List<User> users, Path output) throws Exception;

    /**
     * Tiny record to return two lists from a single method call.
     */
    record ValidationSplit(List<User> valid, List<User> invalid) {}
}