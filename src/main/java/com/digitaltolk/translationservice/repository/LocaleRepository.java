package com.digitaltolk.translationservice.repository;

import com.digitaltolk.translationservice.model.Locale;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LocaleRepository extends JpaRepository<Locale, Long> {
    Locale findByCode(String code);
}