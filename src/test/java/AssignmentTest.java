import org.example.Address;
import org.example.Assignment;
import org.example.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class AssignmentTest {
    @Test
    void calcAssignmentAvg_normalScores() {
        Assignment assignment = new Assignment("Exam 01", 50);
        assignment.getScores().add(80);
        assignment.getScores().add(90);

        double result = assignment.calcAssignmentAvg();
        double expected = 85.0;
        Assertions.assertEquals(expected, result);
    }

    @Test
    void calcAssignmentAvg_normalScoresWithANullValues() {
        Assignment assignment = new Assignment("Exam 01", 50);
        assignment.getScores().add(80);
        assignment.getScores().add(90);
        assignment.getScores().add(null);

        double result = assignment.calcAssignmentAvg();
        double expected = 85.0;
        Assertions.assertEquals(expected, result);
    }

    @Test
    void calcAssignmentAvg_scorewithOnly0 () {
        Assignment assignment = new Assignment("Exam 01", 50);
        assignment.getScores().add(0);

        double result = assignment.calcAssignmentAvg();
        double expected = 0.0;
        Assertions.assertEquals(expected, result);
    }

    @Test
    void generateRandomScore_onlyNullScores() {

        Assignment assignment = new Assignment("Exam01", 50);
        assignment.getScores().add(null);
        assignment.getScores().add(null);
        assignment.getScores().add(null);

        assignment.generateRandomScore();

        for (Integer score : assignment.getScores()) {
            boolean expected = true;
            boolean result = score >= 0 && score <= 100;
            Assertions.assertEquals(expected, result);
        }
    }


    @Test
    void generateRandomScore_onlyRegularsValue() {

        Assignment assignment = new Assignment("Exam01", 50);
        assignment.getScores().add(777);
        assignment.getScores().add(99);
        assignment.getScores().add(144);

        assignment.generateRandomScore();

        for (Integer score : assignment.getScores()) {
            boolean expected = true;
            boolean result = score >= 0 && score <= 100;
            Assertions.assertEquals(expected, result);
        }
    }
}
