package com.itbulls.learnit.jsonlab;

import org.junit.jupiter.api.Test;

import com.itbulls.learnit.jsonlab.model.User;
import com.itbulls.learnit.jsonlab.service.JsonProcessor;
import com.itbulls.learnit.jsonlab.service.UserJsonProcessor;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Run this file with the Lab "Test" button.
 * It drives the entire lab and validates your implementation.
 */
public class UserJsonProcessorTest {

    @Test
    void readSplitWrite_pipeline_works() throws Exception {
        UserJsonProcessor p = new UserJsonProcessor();

        Path input = Path.of("src/test/resources/users.json");

        List<User> users = p.readUsers(input);
        assertEquals(4, users.size(), "should read 4 users from JSON");

        JsonProcessor.ValidationSplit split = p.splitValidInvalid(users);

        // users.json has:
        //  - Alice (valid)
        //  - Bob (invalid email)
        //  - Eve (age 16)
        //  - Max (age 18, valid)
        assertEquals(2, split.valid().size(), "valid users should be 2");
        assertEquals(2, split.invalid().size(), "invalid users should be 2");

        Path tmp = Files.createTempDirectory("jsonlab");
        Path outValid = tmp.resolve("valid.json");
        Path outErrors = tmp.resolve("errors.json");

        p.writeUsers(split.valid(), outValid);
        p.writeUsers(split.invalid(), outErrors);

        assertTrue(Files.exists(outValid), "valid.json should exist");
        assertTrue(Files.exists(outErrors), "errors.json should exist");

        // Basic smoke check: files should be non-empty
        assertTrue(Files.size(outValid) > 2, "valid.json should not be empty");
        assertTrue(Files.size(outErrors) > 2, "errors.json should not be empty");
    }
}
