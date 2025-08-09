package com.digitaltolk.translationservice;

import org.junit.jupiter.api.Test;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

@SpringBootTest
class JwtDemoApplicationTest {

    @MockBean
    private SpringApplication springApplication;

    @Test
    void main_method_should_run() {
        JwtDemoApplication.main(new String[]{});
    }
}