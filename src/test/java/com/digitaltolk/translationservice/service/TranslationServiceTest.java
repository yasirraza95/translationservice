package com.digitaltolk.translationservice.service;

import com.digitaltolk.translationservice.model.Translation;
import com.digitaltolk.translationservice.model.Locale;
import com.digitaltolk.translationservice.model.Tag;
import com.digitaltolk.translationservice.repository.LocaleRepository;
import com.digitaltolk.translationservice.repository.TagRepository;
import com.digitaltolk.translationservice.repository.TranslationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TranslationServiceTest {

    @Mock
    private TranslationRepository translationRepository;
    @Mock
    private LocaleRepository localeRepository;
    @Mock
    private TagRepository tagRepository;

    @InjectMocks
    private TranslationService translationService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    @Test
    void testSave_localeAndTagExist() {
        Locale existingLocale = new Locale("en", "English");
        Tag existingTag = new Tag("core");
        Translation translation = new Translation("test.key", "Test Content", existingLocale, existingTag);

        when(localeRepository.findByCode(existingLocale.getCode())).thenReturn(existingLocale);
        when(tagRepository.findByName(existingTag.getName())).thenReturn(existingTag);
        when(translationRepository.save(any(Translation.class))).thenReturn(translation);

        Translation result = translationService.save(translation);

        assertNotNull(result);
        verify(localeRepository, times(1)).findByCode(existingLocale.getCode());
        verify(tagRepository, times(1)).findByName(existingTag.getName());
        verify(translationRepository, times(1)).save(translation);
    }

    @Test
    void testSave_localeAndTagAreNew() {
        Locale newLocale = new Locale("fr", "French");
        Tag newTag = new Tag("ui");
        Translation translation = new Translation("test.key", "Test Content", newLocale, newTag);

        when(localeRepository.findByCode(newLocale.getCode())).thenReturn(null);
        when(localeRepository.save(any(Locale.class))).thenReturn(newLocale);
        when(tagRepository.findByName(newTag.getName())).thenReturn(null);
        when(tagRepository.save(any(Tag.class))).thenReturn(newTag);
        when(translationRepository.save(any(Translation.class))).thenReturn(translation);

        Translation result = translationService.save(translation);

        assertNotNull(result);
        verify(localeRepository, times(1)).findByCode(newLocale.getCode());
        verify(localeRepository, times(1)).save(newLocale);
        verify(tagRepository, times(1)).findByName(newTag.getName());
        verify(tagRepository, times(1)).save(newTag);
        verify(translationRepository, times(1)).save(translation);
    }

    @Test
    void testFindById_found() {
        Long id = 1L;
        Translation translation = new Translation();
        when(translationRepository.findById(id)).thenReturn(Optional.of(translation));
        Optional<Translation> result = translationService.findById(id);
        assertTrue(result.isPresent());
        assertEquals(translation, result.get());
    }

    @Test
    void testFindById_notFound() {
        Long id = 1L;
        when(translationRepository.findById(id)).thenReturn(Optional.empty());
        Optional<Translation> result = translationService.findById(id);
        assertFalse(result.isPresent());
    }

    @Test
    void testFindAll() {
        List<Translation> translations = Arrays.asList(new Translation(), new Translation());
        when(translationRepository.findAll()).thenReturn(translations);
        List<Translation> result = translationService.findAll();
        assertNotNull(result);
        assertEquals(2, result.size());
    }

    @Test
    void testDeleteById() {
        Long id = 1L;
        translationService.deleteById(id);
        verify(translationRepository, times(1)).deleteById(id);
    }

    @Test
    void testSearchTranslations() {
        String key = "test";
        String content = "content";
        List<Translation> translations = Arrays.asList(new Translation(), new Translation());
        when(translationRepository.findByKeyContainingOrContentContaining(key, content)).thenReturn(translations);
        List<Translation> result = translationService.searchTranslations(key, content);
        assertNotNull(result);
        assertEquals(2, result.size());
    }

    @Test
    void testExportTranslations() {
        String localeCode = "en";
        String tagName = "core";
        Translation t1 = new Translation();
        t1.setKey("hello");
        t1.setContent("Hello World");
        Translation t2 = new Translation();
        t2.setKey("goodbye");
        t2.setContent("Goodbye World");
        List<Translation> translations = Arrays.asList(t1, t2);
        when(translationRepository.findByLocaleCodeAndTagNameOptimized(localeCode, tagName)).thenReturn(translations);
        Map<String, String> result = translationService.exportTranslations(localeCode, tagName);
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("Hello World", result.get("hello"));
        assertEquals("Goodbye World", result.get("goodbye"));
    }
}