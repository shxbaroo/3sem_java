package by.university.lab5;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GradeBookTest {
    @Test
    void storesStudentName() {
        assertEquals("Иван Иванов", new GradeBook("Иван Иванов").getStudentName());
    }

    @Test
    void sortsSessions() {
        GradeBook book = new GradeBook("Студент");
        GradeBook.Session second = book.addSession(2);
        GradeBook.Session first = book.addSession(1);
        assertEquals(List.of(first, second), book.getSortedSessions());
        assertEquals(1, first.getNumber());
    }

    @Test
    void storesExamAndCredits() {
        GradeBook.Session session = new GradeBook("Студент").addSession(1);
        session.addExam("Java", 9);
        session.addCredit("История", true);
        session.addCredit("Английский", false);
        List<GradeBook.Assessment> results = session.getAssessments();
        assertEquals(3, results.size());
        assertEquals("Java", results.get(0).getSubject());
        assertEquals("Экзамен", results.get(0).getType());
        assertEquals("9", results.get(0).getResult());
        assertEquals("Зачёт", results.get(1).getType());
        assertEquals("Зачтено", results.get(1).getResult());
        assertEquals("Не зачтено", results.get(2).getResult());
    }

    @Test
    void rejectsInvalidSessionAndGrades() {
        GradeBook book = new GradeBook("Студент");
        assertThrows(IllegalArgumentException.class, () -> book.addSession(0));
        GradeBook.Session session = book.addSession(1);
        assertThrows(IllegalArgumentException.class, () -> session.addExam("Java", 0));
        assertThrows(IllegalArgumentException.class, () -> session.addExam("Java", 11));
        assertTrue(session.getAssessments().isEmpty());
    }

    @Test
    void runsDemonstration() {
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }
}
