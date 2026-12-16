package ru.mirea.localization.export;

import org.springframework.stereotype.Component;
import ru.mirea.localization.entity.Project;
import ru.mirea.localization.entity.Term;
import ru.mirea.localization.entity.Translation;
import java.util.stream.Collectors;

@Component("jsonExporter")
public class JsonPackageExporter implements PackageExporter {
    @Override
    public String getFormat() {
        return "JSON";
    }

    @Override
    public String export(Project project) {
        String items = project.getTerms().stream()
                .flatMap(term -> term.getTranslations().stream().map(tr -> formatEntry(term, tr)))
                .collect(Collectors.joining(",\n  "));
        return "{\n  \"project\": \"" + escape(project.getName()) + "\",\n  \"items\": [\n  " + items + "\n  ]\n}";
    }

    private String formatEntry(Term term, Translation tr) {
        return String.format(
                "{\"key\": \"%s\", \"source\": \"%s\", \"context\": \"%s\", \"lang\": \"%s\", \"value\": \"%s\", \"status\": \"%s\"}",
                escape(term.getKey()),
                escape(term.getSourceText()),
                escape(term.getContext()),
                escape(tr.getLanguage().getCode()),
                escape(tr.getValue()),
                tr.getStatus()
        );
    }

    private String escape(String text) {
        return text == null ? "" : text.replace("\"", "\\\"");
    }
}
