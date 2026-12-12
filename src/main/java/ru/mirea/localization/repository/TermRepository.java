package ru.mirea.localization.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.mirea.localization.entity.Term;
import java.util.List;

public interface TermRepository extends JpaRepository<Term, Long> {
    List<Term> findByProjectId(Long projectId);
}