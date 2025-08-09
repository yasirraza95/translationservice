package com.digitaltolk.translationservice.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class MessageResponseTest {

    @Test
    void testConstructorAndGetters() {
        // Arrange
        String testMessage = "This is a test message.";

        // Act
        MessageResponse response = new MessageResponse(testMessage);

        // Assert
        assertNotNull(response);
        assertEquals(testMessage, response.getMessage());
    }

    @Test
    void testSetters() {
        // Arrange
        MessageResponse response = new MessageResponse("Initial message.");
        String newMessage = "This is a new message.";

        // Act
        response.setMessage(newMessage);

        // Assert
        assertEquals(newMessage, response.getMessage());
    }
}