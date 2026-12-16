package ru.mirea.localization.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.mirea.localization.entity.LqaIssue;
import java.util.List;

public interface LqaIssueRepository extends JpaRepository<LqaIssue, Long> {
    List<LqaIssue> findByTranslationId(Long translationId);
}
