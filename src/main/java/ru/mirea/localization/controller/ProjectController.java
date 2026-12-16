package ru.mirea.localization.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.mirea.localization.entity.Project;
import ru.mirea.localization.export.CsvPackageExporter;
import ru.mirea.localization.export.JsonPackageExporter;
import ru.mirea.localization.repository.ProjectRepository;
import ru.mirea.localization.service.ProjectService;

@Controller
@RequestMapping("/projects")
@RequiredArgsConstructor
public class ProjectController {
    private final ProjectService projectService;
    private final ProjectRepository projectRepository;
    private final JsonPackageExporter jsonExporter;
    private final CsvPackageExporter csvExporter;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("projects", projectService.findAll());
        model.addAttribute("newProject", new Project());
        return "projects";
    }

    @PostMapping
    public String create(@ModelAttribute Project project) {
        projectService.save(project);
        return "redirect:/projects";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        projectService.deleteById(id);
        return "redirect:/projects";
    }

    @GetMapping("/{id}/export/json")
    public ResponseEntity<String> exportJson(@PathVariable Long id) {
        Project project = projectRepository.findById(id).orElseThrow();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=project_" + id + ".json")
                .contentType(MediaType.APPLICATION_JSON)
                .body(jsonExporter.export(project));
    }

    @GetMapping("/{id}/export/csv")
    public ResponseEntity<String> exportCsv(@PathVariable Long id) {
        Project project = projectRepository.findById(id).orElseThrow();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=project_" + id + ".csv")
                .contentType(MediaType.TEXT_PLAIN)
                .body(csvExporter.export(project));
    }
}
