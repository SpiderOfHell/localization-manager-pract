package ru.mirea.localization.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.mirea.localization.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {
}