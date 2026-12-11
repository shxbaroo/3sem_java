package by.university.lab9.model;

import java.util.List;

public record Paragraph(List<Sentence> sentences) {
    public Paragraph {
        sentences = List.copyOf(sentences);
    }
}
