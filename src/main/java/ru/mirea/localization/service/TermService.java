package ru.mirea.localization.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ru.mirea.localization.entity.Term;
import ru.mirea.localization.repository.ProjectRepository;
import ru.mirea.localization.repository.TermRepository;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TermService {
    private final TermRepository termRepository;
    private final ProjectRepository projectRepository;

    public List<Term> findByProject(Long projectId) {
        return termRepository.findByProjectId(projectId);
    }

    public Term save(Term term) {
        return termRepository.save(term);
    }
}