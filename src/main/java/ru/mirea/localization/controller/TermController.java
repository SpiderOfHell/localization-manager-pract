package ru.mirea.localization.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.mirea.localization.entity.Project;
import ru.mirea.localization.entity.Term;
import ru.mirea.localization.repository.ProjectRepository;
import ru.mirea.localization.repository.TranslationRepository;
import ru.mirea.localization.service.TermService;

import java.util.List;

@Controller
@RequestMapping("/projects/{projectId}/terms")
@RequiredArgsConstructor
public class TermController {
    private final TermService termService;
    private final ProjectRepository projectRepository;
    private final TranslationRepository translationRepository;

    @GetMapping
    public String list(@PathVariable Long projectId, Model model) {
        Project project = projectRepository.findById(projectId).orElseThrow();
        List<Term> terms = termService.findByProject(projectId);

        long totalTerms = terms.size();
        long totalTranslations = translationRepository.findAll().stream()
                .filter(t -> t.getTerm().getProject().getId().equals(projectId))
                .count();
        long progress = totalTerms == 0 ? 0 : Math.min(100, (totalTranslations * 100) / totalTerms);

        model.addAttribute("project", project);
        model.addAttribute("terms", terms);
        model.addAttribute("progress", progress);
        model.addAttribute("newTerm", new Term());
        return "terms";
    }

    @PostMapping
    public String create(@PathVariable Long projectId, @ModelAttribute Term term) {
        term.setProject(projectRepository.findById(projectId).orElseThrow());
        termService.save(term);
        return "redirect:/projects/" + projectId + "/terms";
    }
}