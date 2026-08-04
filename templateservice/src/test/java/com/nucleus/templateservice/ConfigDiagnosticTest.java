package com.nucleus.templateservice;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.fail;

@SpringBootTest
public class ConfigDiagnosticTest {

    @Value("${spring.data.mongodb.uri:NOT_SET}")
    private String mongoUri;

    @Value("${spring.data.mongodb.database:NOT_SET}")
    private String mongoDatabase;

    @Test
    void printResolvedMongoConfig() {
        System.out.println("=====================================");
        System.out.println("RESOLVED spring.data.mongodb.uri: " + mongoUri);
        System.out.println("RESOLVED spring.data.mongodb.database: " + mongoDatabase);
        System.out.println("=====================================");

        // Force the test to fail loudly if it's still pointing at localhost,
        // so this is impossible to miss in the test output.
        if (mongoUri.contains("localhost")) {
            fail("Mongo URI is resolving to localhost instead of Atlas! Value was: " + mongoUri);
        }
    }
}