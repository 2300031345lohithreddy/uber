package com.fare.fare_backend;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")   // 👈 this ensures application-test.properties is loaded
class FareBackendApplicationTests {

    @Test
    void contextLoads() {
        // Will pass if Spring context starts successfully
    }
}
