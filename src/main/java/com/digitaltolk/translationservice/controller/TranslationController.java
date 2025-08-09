package com.digitaltolk.translationservice.controller;

import com.digitaltolk.translationservice.model.Translation;
import com.digitaltolk.translationservice.repository.TranslationRepository;
import com.digitaltolk.translationservice.service.TranslationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/translations")
public class TranslationController {

    @Autowired
    private TranslationService translationService;

    @Autowired
    private TranslationRepository translationRepository;

    @GetMapping
    public Page<Translation> getTranslations(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        return translationRepository.findAll(pageable);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Translation> getTranslationById(@PathVariable Long id) {
        Optional<Translation> translation = translationRepository.findByIdWithLocaleAndTag(id);
        return translation.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Translation> createTranslation(@RequestBody Translation translation) {
        Translation savedTranslation = translationService.save(translation);
        return new ResponseEntity<>(savedTranslation, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Translation> updateTranslation(@PathVariable Long id, @RequestBody Translation translationDetails) {
        Optional<Translation> existingTranslation = translationService.findById(id);
        if (existingTranslation.isPresent()) {
            Translation translation = existingTranslation.get();
            translation.setKey(translationDetails.getKey());
            translation.setContent(translationDetails.getContent());
            translation.setLocale(translationDetails.getLocale());
            translation.setTag(translationDetails.getTag());
            Translation updatedTranslation = translationService.save(translation);
            return ResponseEntity.ok(updatedTranslation);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTranslation(@PathVariable Long id) {
        if (translationService.findById(id).isPresent()) {
            translationService.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/search")
    public ResponseEntity<Page<Translation>> searchTranslations(
            @RequestParam(value = "key", required = false) String key,
            @RequestParam(value = "content", required = false) String content,
            @RequestParam(value = "tagName", required = false) String tagName,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Translation> translationsPage = translationRepository.findByKeyOrContentOrTag(key, content, tagName, pageable);
        return ResponseEntity.ok(translationsPage);
    }

    @GetMapping("/export")
    public ResponseEntity<Map<String, String>> getExportTranslations(@RequestParam("localeCode") String localeCode, @RequestParam("tagName") String tagName) {
        List<Translation> translations = translationRepository.findByLocaleCodeAndTagNameWithDetails(localeCode, tagName);

        Map<String, String> exportMap = translations.stream()
                .collect(Collectors.toMap(
                        Translation::getKey,
                        Translation::getContent
                ));

        return ResponseEntity.ok(exportMap);
    }
}