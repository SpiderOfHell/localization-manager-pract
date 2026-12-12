package ru.mirea.localization.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.mirea.localization.entity.Language;
import ru.mirea.localization.repository.LanguageRepository;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner initDatabase(LanguageRepository languageRepository) {
        return args -> {
            if (languageRepository.count() == 0) {
                languageRepository.save(new Language("ru", "Русский"));
                languageRepository.save(new Language("en", "English"));
            }
        };
    }
}