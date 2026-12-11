package by.university.lab9.model;

import java.util.List;

public record Text(List<Paragraph> paragraphs) {
    public Text {
        paragraphs = List.copyOf(paragraphs);
    }

    public List<Sentence> sentences() {
        return paragraphs.stream().flatMap(p -> p.sentences().stream()).toList();
    }
}
