import org.example.Course;
import org.junit.jupiter.api.Test;

public class CourseTest {
    @Test
    void registerStudent_addsEverywhere() {
        // Prepare: a course with 2 assignments, and a student
        Course course = ...;              // your Course constructor
        course.addAssignment("Exam01", 40);
        course.addAssignment("Exam02", 60);
        Student student = ...;            // your Student constructor

        // Call
        boolean result = course.registerStudent(student);

        // Check EVERYTHING
        Assertions.assertTrue(result);
        Assertions.assertTrue(course.getRegisteredStudents().contains(student));
        Assertions.assertEquals(1, course.getAssignments().get(0).getScores().size());
        Assertions.assertEquals(1, course.getAssignments().get(1).getScores().size());
        Assertions.assertEquals(1, course.getFinalScores().size());
    }
}
