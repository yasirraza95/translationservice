package com.digitaltolk.translationservice.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class UserTest {

    private User user;

    @BeforeEach
    void setUp() {
        user = new User();
    }

    @Test
    void testNoArgsConstructor() {
        assertNotNull(user);
    }

    @Test
    void testParameterizedConstructor() {
        Long id = 1L;
        String username = "testuser";
        String password = "password";

        User newUser = new User(id, username, password);

        assertNotNull(newUser);
        assertEquals(id, newUser.getId());
        assertEquals(username, newUser.getUsername());
        assertEquals(password, newUser.getPassword());
    }

    @Test
    void testIdGettersAndSetters() {
        Long id = 1L;
        user.setId(id);
        assertEquals(id, user.getId());
    }

    @Test
    void testUsernameGettersAndSetters() {
        String username = "testuser";
        user.setUsername(username);
        assertEquals(username, user.getUsername());
    }

    @Test
    void testPasswordGettersAndSetters() {
        String password = "password";
        user.setPassword(password);
        assertEquals(password, user.getPassword());
    }
}