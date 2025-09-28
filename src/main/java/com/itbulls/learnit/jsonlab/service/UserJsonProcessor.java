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
        if (input == null || !Files.exists(input)) {
            throw new IOException("Input file not found: " + input);
        }
        CollectionType type = mapper.getTypeFactory()
                .constructCollectionType(List.class, User.class);
        return mapper.readValue(input.toFile(), type);
    }

    @Override
    public ValidationSplit splitValidInvalid(List<User> users) {
        List<User> valid = new ArrayList<>();
        List<User> invalid = new ArrayList<>();
        if (users != null) {
            for (User u : users) {
                if (validator.isValid(u)) valid.add(u);
                else invalid.add(u);
            }
        }
        return new ValidationSplit(valid, invalid);
    }

    @Override
    public void writeUsers(List<User> users, Path output) throws Exception {
        if (output == null) throw new IllegalArgumentException("output is null");
        Path parent = output.getParent();
        if (parent != null) Files.createDirectories(parent);
        // Write array JSON; empty list -> "[]"
        mapper.writerWithDefaultPrettyPrinter().writeValue(output.toFile(), users == null ? List.of() : users);
    }
}