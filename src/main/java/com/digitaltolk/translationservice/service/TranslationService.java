package com.digitaltolk.translationservice.service;

import com.digitaltolk.translationservice.model.Locale;
import com.digitaltolk.translationservice.model.Tag;
import com.digitaltolk.translationservice.model.Translation;
import com.digitaltolk.translationservice.repository.LocaleRepository;
import com.digitaltolk.translationservice.repository.TagRepository;
import com.digitaltolk.translationservice.repository.TranslationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TranslationService {

    @Autowired
    private TranslationRepository translationRepository;
    @Autowired
    private LocaleRepository localeRepository;
    @Autowired
    private TagRepository tagRepository;

    public Translation save(Translation translation) {
        Locale locale = localeRepository.findByCode(translation.getLocale().getCode());
        if (locale == null) {
            locale = localeRepository.save(translation.getLocale());
        }
        Tag tag = tagRepository.findByName(translation.getTag().getName());
        if (tag == null) {
            tag = tagRepository.save(translation.getTag());
        }
        translation.setLocale(locale);
        translation.setTag(tag);
        return translationRepository.save(translation);
    }

    public Optional<Translation> findById(Long id) {
        return translationRepository.findById(id);
    }

    public List<Translation> findAll() {
        return translationRepository.findAll();
    }

    public void deleteById(Long id) {
        translationRepository.deleteById(id);
    }

    public List<Translation> searchTranslations(String key, String content) {
        return translationRepository.findByKeyContainingOrContentContaining(key, content);
    }

    public Map<String, String> exportTranslations(String localeCode, String tagName) {
        List<Translation> translations = translationRepository.findByLocaleCodeAndTagNameOptimized(localeCode, tagName);
        return translations.stream()
                .collect(Collectors.toMap(Translation::getKey, Translation::getContent));
    }
}