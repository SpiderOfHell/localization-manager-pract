package ru.mirea.localization.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.mirea.localization.entity.Language;

public interface LanguageRepository extends JpaRepository<Language, Long> {
}