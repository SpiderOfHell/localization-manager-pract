package ru.mirea.localization.export;

import ru.mirea.localization.entity.Project;

public interface PackageExporter {
    String getFormat();
    String export(Project project);
}
