package com.digitaltolk.translationservice.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

class TranslationTest {

    private Translation translation;
    private Locale testLocale;
    private Tag testTag;

    @BeforeEach
    void setUp() {
        translation = new Translation();
        testLocale = new Locale("en", "English");
        testTag = new Tag("core");
    }

    @Test
    void testNoArgsConstructor() {
        assertNotNull(translation);
    }

    @Test
    void testParameterizedConstructor() {
        String key = "test.key";
        String content = "Test Content";
        Translation newTranslation = new Translation(key, content, testLocale, testTag);

        assertNotNull(newTranslation);
        assertEquals(key, newTranslation.getKey());
        assertEquals(content, newTranslation.getContent());
        assertEquals(testLocale, newTranslation.getLocale());
        assertEquals(testTag, newTranslation.getTag());
    }

    @Test
    void testGettersAndSetters() {
        Long id = 1L;
        String key = "test.key";
        String content = "Test Content";
        LocalDateTime now = LocalDateTime.now();

        translation.setId(id);
        translation.setKey(key);
        translation.setContent(content);
        translation.setLocale(testLocale);
        translation.setTag(testTag);
        translation.setCreatedAt(now);
        translation.setUpdatedAt(now);

        assertEquals(id, translation.getId());
        assertEquals(key, translation.getKey());
        assertEquals(content, translation.getContent());
        assertEquals(testLocale, translation.getLocale());
        assertEquals(testTag, translation.getTag());
        assertEquals(now, translation.getCreatedAt());
        assertEquals(now, translation.getUpdatedAt());
    }

    @Test
    void testOnCreateLifecycleCallback() {
        translation.onCreate();
        assertNotNull(translation.getCreatedAt());
        assertNotNull(translation.getUpdatedAt());
        assertEquals(translation.getCreatedAt(), translation.getUpdatedAt());
    }

    @Test
    void testOnUpdateLifecycleCallback() throws InterruptedException {
        translation.onCreate();
        LocalDateTime oldUpdatedAt = translation.getUpdatedAt();
        Thread.sleep(10); // Pause to ensure time difference
        translation.onUpdate();

        assertNotNull(translation.getUpdatedAt());
        assertNotEquals(oldUpdatedAt, translation.getUpdatedAt());
    }
}