import org.example.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.example.Student.Gender.FEMALE;

public class CourseTest {
    @Test
    void registerStudent_addsEverywhere() {
        Course course = new Course("Math", 2.1, new Department("music") );
        Assignment assignment = new Assignment("Exam 01", 2.3);
        course.addAssignment("Exam01", 40);
        course.addAssignment("Exam02", 60);
        Student student = new Student("Diego", new Address(123, "perras", "Montreal", Address.Province.AB, "D3D2D4"), Student.Gender.FEMALE,new Department("Music"));
        boolean result = course.registerStudent(student);

        Assertions.assertTrue(result);
        Assertions.assertTrue(course.getRegisteredStudent().contains(student));
        Assertions.assertEquals(1, course.getAssignments().get(0).getScores().size());
        Assertions.assertEquals(1, course.getAssignments().get(1).getScores().size());
        Assertions.assertEquals(1, course.getFinalScores().size());
    }

}
