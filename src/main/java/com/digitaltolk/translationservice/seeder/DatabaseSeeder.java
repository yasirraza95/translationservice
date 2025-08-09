package com.digitaltolk.translationservice.seeder;

import com.digitaltolk.translationservice.model.Tag;
import com.digitaltolk.translationservice.model.Translation;
import com.digitaltolk.translationservice.repository.LocaleRepository;
import com.digitaltolk.translationservice.repository.TagRepository;
import com.digitaltolk.translationservice.repository.TranslationRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.digitaltolk.translationservice.model.Locale;

import java.util.*;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    private final com.digitaltolk.translationservice.repository.TranslationRepository translationRepository;
    private final LocaleRepository localeRepository;
    private final TagRepository tagRepository;
    private final Random random = new Random();
    @Value("${app.seeder.record-count}")
    private int recordCount;

    public DatabaseSeeder(TranslationRepository translationRepository,
                          LocaleRepository localeRepository,
                          TagRepository tagRepository) {
        this.translationRepository = translationRepository;
        this.localeRepository = localeRepository;
        this.tagRepository = tagRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Seeding database with 100,000 translations...");

        if (translationRepository.count() == 0) {
            translationRepository.deleteAll();
            localeRepository.deleteAll();
            tagRepository.deleteAll();

            Locale en = localeRepository.save(new Locale("en", "English"));
            Locale fr = localeRepository.save(new Locale("fr", "French"));
            Locale es = localeRepository.save(new Locale("es", "Spanish"));

            Tag mobile = tagRepository.save(new Tag("mobile"));
            Tag desktop = tagRepository.save(new Tag("desktop"));
            Tag web = tagRepository.save(new Tag("web"));

            List<Locale> locales = Arrays.asList(en, fr, es);
            List<Tag> tags = Arrays.asList(mobile, desktop, web);


            List<Translation> translationsToSave = new ArrayList<>(recordCount);

            for (int i = 0; i < recordCount; i++) {
                String key = "key_" + i;
                String content = "content_" + i + " " + (i % 2 == 0 ? "mobile" : "web");
                Locale locale = locales.get(random.nextInt(locales.size()));
                Tag tag = tags.get(random.nextInt(tags.size()));

                translationsToSave.add(new Translation(key, content, locale, tag));
            }

            translationRepository.saveAll(translationsToSave);

            System.out.println("Database seeding complete. " + translationRepository.count() + " records created.");
        } else {
            System.out.println("Database already contains records. Seeder skipped.");
        }
    }

    private void populateDatabase() {

    }
}