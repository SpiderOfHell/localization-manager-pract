package ru.mirea.localization.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import ru.mirea.localization.entity.Translation;
import ru.mirea.localization.entity.TranslationStatus;
import ru.mirea.localization.repository.TranslationRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TranslationService {
    private final TranslationRepository translationRepository;

    public List<Translation> findByTermId(Long termId) {
        return translationRepository.findByTermId(termId);
    }

    public Translation save(Translation translation) {
        return translationRepository.save(translation);
    }

    public void changeStatus(Long translationId, TranslationStatus newStatus) {
        boolean isManager = SecurityContextHolder.getContext().getAuthentication()
                .getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_MANAGER"));
        
        if (!isManager) {
            throw new AccessDeniedException("Только менеджер может менять статус");
        }

        Translation t = translationRepository.findById(translationId)
                .orElseThrow(() -> new IllegalArgumentException("Перевод не найден"));
        t.setStatus(newStatus);
        translationRepository.save(t);
    }
}