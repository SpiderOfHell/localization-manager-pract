package ru.mirea.localization.export;

import org.springframework.stereotype.Component;
import ru.mirea.localization.entity.Project;
import ru.mirea.localization.entity.Term;
import ru.mirea.localization.entity.Translation;

@Component("csvExporter")
public class CsvPackageExporter implements PackageExporter {
    @Override
    public String getFormat() {
        return "CSV";
    }

    @Override
    public String export(Project project) {
        StringBuilder sb = new StringBuilder("key;source_text;context;language;translation;status\n");
        for (Term term : project.getTerms()) {
            for (Translation tr : term.getTranslations()) {
                sb.append(term.getKey()).append(";")
                  .append(term.getSourceText()).append(";")
                  .append(term.getContext() != null ? term.getContext() : "").append(";")
                  .append(tr.getLanguage().getCode()).append(";")
                  .append(tr.getValue()).append(";")
                  .append(tr.getStatus()).append("\n");
            }
        }
        return sb.toString();
    }
}
