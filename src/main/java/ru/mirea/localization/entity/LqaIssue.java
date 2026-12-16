package ru.mirea.localization.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "lqa_issues")
@Getter
@Setter
@NoArgsConstructor
public class LqaIssue extends BaseEntity {
    @ManyToOne(optional = false)
    @JoinColumn(name = "translation_id")
    private Translation translation;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private boolean resolved = false;
}
