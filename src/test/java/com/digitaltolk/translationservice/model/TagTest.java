package com.digitaltolk.translationservice.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

class TagTest {

    private Tag tag;

    @BeforeEach
    void setUp() {
        tag = new Tag();
    }

    @Test
    void testNoArgsConstructor() {
        assertNotNull(tag);
    }

    @Test
    void testNameConstructor() {
        String tagName = "test-tag";
        Tag newTag = new Tag(tagName);
        assertNotNull(newTag);
        assertEquals(tagName, newTag.getName());
    }

    @Test
    void testIdGettersAndSetters() {
        Long tagId = 1L;
        tag.setId(tagId);
        assertEquals(tagId, tag.getId());
    }

    @Test
    void testNameGettersAndSetters() {
        String tagName = "test-tag";
        tag.setName(tagName);
        assertEquals(tagName, tag.getName());
    }

    @Test
    void testCreatedAtAndUpdatedAtGettersAndSetters() {
        LocalDateTime now = LocalDateTime.now();
        tag.setCreatedAt(now);
        tag.setUpdatedAt(now);
        assertEquals(now, tag.getCreatedAt());
        assertEquals(now, tag.getUpdatedAt());
    }

    @Test
    void testOnCreateLifecycleCallback() {
        tag.onCreate();
        assertNotNull(tag.getCreatedAt());
        assertNotNull(tag.getUpdatedAt());
    }

    @Test
    void testEqualsWithNullAndDifferentClass() {
        Tag tag1 = new Tag("test-tag");
        assertNotEquals(tag1, null);
        assertNotEquals(tag1, new String("not a tag"));
    }

    @Test
    void testOnUpdateLifecycleCallback() throws InterruptedException {
        tag.onCreate();
        LocalDateTime oldUpdatedAt = tag.getUpdatedAt();
        Thread.sleep(10);
        tag.onUpdate();
        assertNotNull(tag.getUpdatedAt());
        assertNotEquals(oldUpdatedAt, tag.getUpdatedAt());
    }

    @Test
    void testEqualsAndHashCode() {
        Tag tag1 = new Tag("tag1");
        tag1.setId(1L);

        Tag tag2 = new Tag("tag1");
        tag2.setId(1L);

        Tag tag3 = new Tag("tag2");
        tag3.setId(2L);

        assertEquals(tag1, tag2);
        assertNotEquals(tag1, tag3);
        assertEquals(tag1.hashCode(), tag2.hashCode());
    }

    @Test
    void testToString() {
        tag.setId(1L);
        tag.setName("test-tag");
        tag.setCreatedAt(LocalDateTime.of(2025, 1, 1, 10, 0));
        tag.setUpdatedAt(LocalDateTime.of(2025, 1, 1, 11, 0));

        String expectedString = "Tag{id=1, name='test-tag', createdAt=2025-01-01T10:00, updatedAt=2025-01-01T11:00}";
        String actualString = tag.toString();
        assertEquals(expectedString, actualString);
    }
}