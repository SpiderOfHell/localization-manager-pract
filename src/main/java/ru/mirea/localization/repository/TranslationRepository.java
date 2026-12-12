package ru.mirea.localization.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.mirea.localization.entity.Translation;
import java.util.List;

public interface TranslationRepository extends JpaRepository<Translation, Long> {
    List<Translation> findByTermId(Long termId);

    @Query("SELECT t FROM Translation t WHERE LOWER(t.value) LIKE LOWER(CONCAT('%', :query, '%'))")
    List<Translation> searchTranslations(@Param("query") String query);
}