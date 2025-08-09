package com.digitaltolk.translationservice.repository;

import com.digitaltolk.translationservice.model.Translation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TranslationRepository extends JpaRepository<Translation, Long> {

    @Query("SELECT t FROM Translation t JOIN FETCH t.locale JOIN FETCH t.tag WHERE t.id = :id")
    Optional<Translation> findByIdWithLocaleAndTag(Long id);

    @Query(
            value = "SELECT t FROM Translation t JOIN FETCH t.locale JOIN FETCH t.tag",
            countQuery = "SELECT count(t) FROM Translation t"
    )
    Page<Translation> findAll(Pageable pageable);

    @Query("SELECT t FROM Translation t JOIN FETCH t.locale l JOIN FETCH t.tag tg WHERE l.code = :localeCode AND tg.name = :tagName")
    List<Translation> findByLocaleCodeAndTagNameWithDetails(@Param("localeCode") String localeCode, @Param("tagName") String tagName);

    @Query(value = "SELECT t FROM Translation t JOIN FETCH t.locale l JOIN FETCH t.tag tg WHERE " +
            "(:key IS NULL OR t.key LIKE CONCAT('%', :key, '%')) AND " +
            "(:content IS NULL OR t.content LIKE CONCAT('%', :content, '%')) AND " +
            "(:tagName IS NULL OR tg.name LIKE CONCAT('%', :tagName, '%'))",
            countQuery = "SELECT count(t) FROM Translation t JOIN t.tag tg WHERE " +
                    "(:key IS NULL OR t.key LIKE CONCAT('%', :key, '%')) AND " +
                    "(:content IS NULL OR t.content LIKE CONCAT('%', :content, '%')) AND " +
                    "(:tagName IS NULL OR tg.name LIKE CONCAT('%', :tagName, '%'))")
    Page<Translation> findByKeyOrContentOrTag(
            @Param("key") String key,
            @Param("content") String content,
            @Param("tagName") String tagName,
            Pageable pageable);


    @Query("SELECT t FROM Translation t LEFT JOIN FETCH t.locale l LEFT JOIN FETCH t.tag tg WHERE l.code = :localeCode AND tg.name = :tagName")
    List<Translation> findByLocaleCodeAndTagNameOptimized(@Param("localeCode") String localeCode, @Param("tagName") String tagName);

    List<Translation> findByKeyContainingOrContentContaining(String key, String content);
}