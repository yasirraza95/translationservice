package com.digitaltolk.translationservice.repository;

import com.digitaltolk.translationservice.model.Tag;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TagRepository extends JpaRepository<Tag, Long> {
    Tag findByName(String name);
}