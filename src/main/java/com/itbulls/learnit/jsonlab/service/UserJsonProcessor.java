package com.itbulls.learnit.jsonlab.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.itbulls.learnit.jsonlab.model.User;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class UserJsonProcessor implements JsonProcessor {

    private final ObjectMapper mapper = new ObjectMapper();
    private final UserValidator validator = new UserValidator();

    @Override
    public List<User> readUsers(Path input) throws Exception {
        // TODO: read JSON array from "input" into List<User> using Jackson
        // HINT: use mapper.getTypeFactory().constructCollectionType(List.class, User.class)
        return List.of();
    }

    @Override
    public ValidationSplit splitValidInvalid(List<User> users) {
        // TODO: iterate and split into valid and invalid lists using validator.isValid(...)
        return new ValidationSplit(List.of(), List.of());
    }

    @Override
    public void writeUsers(List<User> users, Path output) throws Exception {
        // TODO: ensure parent directory exists, then write users as JSON array
        // HINT: Files.createDirectories(output.getParent())
    }
}
