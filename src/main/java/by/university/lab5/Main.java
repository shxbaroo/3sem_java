package by.university.lab5;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {
    private static final Logger LOGGER = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        GradeBook book = new GradeBook("Иван Иванов");

        GradeBook.Session second = book.addSession(2);
        second.addExam("Программирование", 9);
        second.addCredit("Физкультура", true);

        GradeBook.Session first = book.addSession(1);
        first.addExam("Математика", 8);
        first.addExam("Информатика", 10);
        first.addCredit("История", true);
        first.addCredit("Английский язык", false);

        LOGGER.debug("Созданы записи о двух сессиях");
        LOGGER.info("Зачётная книжка: {}", book.getStudentName());

        for (GradeBook.Session session : book.getSortedSessions()) {
            LOGGER.info("Сессия № {}", session.getNumber());
            for (GradeBook.Assessment assessment : session.getAssessments()) {
                LOGGER.info("{} | {} | {}", assessment.getSubject(),
                        assessment.getType(), assessment.getResult());
            }
        }
    }
}
