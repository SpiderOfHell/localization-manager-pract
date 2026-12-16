package ru.mirea.localization.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import ru.mirea.localization.service.LqaIssueService;

@Controller
@RequestMapping("/terms/{termId}/translations/{translationId}/lqa")
@RequiredArgsConstructor
public class LqaController {
    private final LqaIssueService lqaIssueService;

    @PostMapping
    public String addIssue(@PathVariable Long termId,
                           @PathVariable Long translationId,
                           @RequestParam String description) {
        lqaIssueService.createIssue(translationId, description);
        return "redirect:/terms/" + termId + "/translations";
    }

    @PostMapping("/{issueId}/resolve")
    public String resolveIssue(@PathVariable Long termId,
                               @PathVariable Long translationId,
                               @PathVariable Long issueId) {
        lqaIssueService.resolveIssue(issueId);
        return "redirect:/terms/" + termId + "/translations";
    }
}
