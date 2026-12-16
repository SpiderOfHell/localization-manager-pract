package ru.mirea.localization;

import org.junit.jupiter.api.Test;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import ru.mirea.localization.entity.*;
import ru.mirea.localization.export.CsvPackageExporter;
import ru.mirea.localization.export.JsonPackageExporter;
import ru.mirea.localization.repository.TranslationRepository;
import ru.mirea.localization.service.TranslationService;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LocalizationServiceTest {

    @Test
    void translatorCannotChangeTranslationStatus() {
        TranslationRepository repo = mock(TranslationRepository.class);
        TranslationService service = new TranslationService(repo);

        var auth = new UsernamePasswordAuthenticationToken(
                "translator", "pass", List.of(new SimpleGrantedAuthority("ROLE_TRANSLATOR"))
        );
        SecurityContextHolder.getContext().setAuthentication(auth);

        assertThrows(AccessDeniedException.class, () ->
                service.changeStatus(1L, TranslationStatus.APPROVED)
        );
    }

    @Test
    void managerCanChangeTranslationStatus() {
        TranslationRepository repo = mock(TranslationRepository.class);
        Translation translation = new Translation();
        translation.setStatus(TranslationStatus.NEW);
        when(repo.findById(1L)).thenReturn(Optional.of(translation));

        TranslationService service = new TranslationService(repo);
        var auth = new UsernamePasswordAuthenticationToken(
                "manager", "pass", List.of(new SimpleGrantedAuthority("ROLE_MANAGER"))
        );
        SecurityContextHolder.getContext().setAuthentication(auth);

        service.changeStatus(1L, TranslationStatus.APPROVED);
        assertEquals(TranslationStatus.APPROVED, translation.getStatus());
        verify(repo, times(1)).save(translation);
    }

    @Test
    void exportersProduceValidOutput() {
        Project project = new Project();
        project.setName("TestGame");

        Term term = new Term();
        term.setKey("ui.play");
        term.setSourceText("Play");
        term.setContext("Main button");

        Translation tr = new Translation();
        tr.setLanguage(new Language("ru", "Русский"));
        tr.setValue("Играть");
        tr.setStatus(TranslationStatus.APPROVED);
        term.getTranslations().add(tr);
        project.getTerms().add(term);

        CsvPackageExporter csvExporter = new CsvPackageExporter();
        JsonPackageExporter jsonExporter = new JsonPackageExporter();

        String csv = csvExporter.export(project);
        String json = jsonExporter.export(project);

        assertTrue(csv.contains("ui.play;Play;Main button;ru;Играть;APPROVED"));
        assertTrue(json.contains("\"project\": \"TestGame\""));
        assertTrue(json.contains("\"value\": \"Играть\""));
    }
}
