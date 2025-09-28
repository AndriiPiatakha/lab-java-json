package com.itbulls.learnit.jsonlab;

import java.nio.file.Path;
import java.util.List;

import com.itbulls.learnit.jsonlab.model.User;
import com.itbulls.learnit.jsonlab.service.UserJsonProcessor;

/**
 * Small helper main for learners who want to run the pipeline manually.
 * Not required for grading; tests drive the lab.
 */
public class Application {
    public static void main(String[] args) throws Exception {
        // Example paths (adjust as you like when running locally):
        Path input = Path.of("src/test/resources/users.json");
        Path outValid = Path.of("data/valid.json");
        Path outErrors = Path.of("data/errors.json");

        UserJsonProcessor processor = new UserJsonProcessor();

        List<User> users = processor.readUsers(input);
        var split = processor.splitValidInvalid(users);
        processor.writeUsers(split.valid(), outValid);
        processor.writeUsers(split.invalid(), outErrors);

        System.out.println("Done. Wrote: " + outValid + " and " + outErrors);
    }
}