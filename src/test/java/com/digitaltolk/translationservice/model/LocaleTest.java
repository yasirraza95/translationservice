package com.digitaltolk.translationservice.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

class LocaleTest {

    private Locale locale;

    @BeforeEach
    void setUp() {
        locale = new Locale();
    }

    @Test
    void testNoArgsConstructor() {
        assertNotNull(locale);
    }

    @Test
    void testParameterizedConstructor() {

        String code = "en";
        String name = "English";

        Locale newLocale = new Locale(code, name);
        assertNotNull(newLocale);
        assertEquals(code, newLocale.getCode());
        assertEquals(name, newLocale.getName());
    }

    @Test
    void testIdGettersAndSetters() {
        Long localeId = 1L;
        locale.setId(localeId);
        assertEquals(localeId, locale.getId());
    }

    @Test
    void testCodeGettersAndSetters() {
        String code = "fr";
        locale.setCode(code);
        assertEquals(code, locale.getCode());
    }

    @Test
    void testNameGettersAndSetters() {
        String name = "French";
        locale.setName(name);
        assertEquals(name, locale.getName());
    }

    @Test
    void testOnCreateLifecycleCallback() {
        locale.onCreate();
        assertNotNull(locale.getCreatedAt());
        assertNotNull(locale.getUpdatedAt());
    }

    @Test
    void testOnUpdateLifecycleCallback() throws InterruptedException {
        locale.onCreate();
        LocalDateTime oldUpdatedAt = locale.getUpdatedAt();
        Thread.sleep(10);
        locale.onUpdate();
        assertNotNull(locale.getUpdatedAt());
        assertNotEquals(oldUpdatedAt, locale.getUpdatedAt());
    }
}