package ru.mirea.localization.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.mirea.localization.entity.LqaIssue;
import ru.mirea.localization.entity.Translation;
import ru.mirea.localization.repository.LqaIssueRepository;
import ru.mirea.localization.repository.TranslationRepository;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LqaIssueService {
    private final LqaIssueRepository lqaIssueRepository;
    private final TranslationRepository translationRepository;

    public List<LqaIssue> findByTranslationId(Long translationId) {
        return lqaIssueRepository.findByTranslationId(translationId);
    }

    public LqaIssue createIssue(Long translationId, String description) {
        Translation translation = translationRepository.findById(translationId)
                .orElseThrow(() -> new IllegalArgumentException("Перевод не найден"));
        LqaIssue issue = new LqaIssue();
        issue.setTranslation(translation);
        issue.setDescription(description);
        issue.setResolved(false);
        return lqaIssueRepository.save(issue);
    }

    public void resolveIssue(Long issueId) {
        LqaIssue issue = lqaIssueRepository.findById(issueId)
                .orElseThrow(() -> new IllegalArgumentException("Замечание LQA не найдено"));
        issue.setResolved(true);
        lqaIssueRepository.save(issue);
    }
}
