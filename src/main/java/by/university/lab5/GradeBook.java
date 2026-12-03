package by.university.lab5;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class GradeBook {
    private final String studentName;
    private final List<Session> sessions = new ArrayList<>();

    public GradeBook(String studentName) {
        this.studentName = studentName;
    }

    public String getStudentName() {
        return studentName;
    }

    public Session addSession(int number) {
        Session session = new Session(number);
        sessions.add(session);
        return session;
    }

    public List<Session> getSortedSessions() {
        List<Session> sorted = new ArrayList<>(sessions);
        sorted.sort(new Comparator<Session>() {
            @Override
            public int compare(Session first, Session second) {
                return Integer.compare(first.getNumber(), second.getNumber());
            }
        });
        return sorted;
    }

    public class Session {
        private final int number;
        private final List<Assessment> assessments = new ArrayList<>();

        private Session(int number) {
            if (number <= 0) {
                throw new IllegalArgumentException("Номер сессии должен быть положительным");
            }
            this.number = number;
        }

        public int getNumber() {
            return number;
        }

        public void addExam(String subject, int grade) {
            if (grade < 1 || grade > 10) {
                throw new IllegalArgumentException("Оценка должна быть от 1 до 10");
            }
            assessments.add(new Assessment(subject, "Экзамен", String.valueOf(grade)));
        }

        public void addCredit(String subject, boolean passed) {
            assessments.add(new Assessment(subject, "Зачёт",
                    passed ? "Зачтено" : "Не зачтено"));
        }

        public List<Assessment> getAssessments() {
            return List.copyOf(assessments);
        }
    }

    public class Assessment {
        private final String subject;
        private final String type;
        private final String result;

        private Assessment(String subject, String type, String result) {
            this.subject = subject;
            this.type = type;
            this.result = result;
        }

        public String getSubject() {
            return subject;
        }

        public String getType() {
            return type;
        }

        public String getResult() {
            return result;
        }
    }
}
