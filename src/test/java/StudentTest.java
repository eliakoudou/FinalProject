import org.example.Course;
import org.example.Department;
import org.example.Student;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StudentTest {
    @Test
    void registerCourse_normalCourse() {
        Department dept = new Department("science");
        Course course = new Course("biology", 7, dept);
        course.addAssignment("Exam2", 40);
        Student s1 = new Student("Chloe", Student.Gender.FEMALE,null,dept);

        s1.registerCourse(course);

        boolean expected = true;
        boolean result = course.getAssignments().get(0).getScores().contains(null);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void registerCourse_sameCourseTwice() {
        Department dept = new Department("Arts");
        Course course = new Course("Films", 5, dept);
        Student s1 = new Student("Tommy", Student.Gender.MALE, null, dept);

        s1.registerCourse(course);

        boolean expected = false;
        boolean result = s1.registerCourse(course);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void dropCourse_registeredStudent() {
        Department dept = new Department("Arts");
        Course course = new Course("Films", 5, dept);
        Student s1 = new Student("Tommy", Student.Gender.MALE, null, dept);

        s1.registerCourse(course);

        boolean expected = true;
        boolean result = s1.dropCourse(course);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void dropCourse_notRegisteredStudent() {
        Department dept = new Department("Arts");
        Course course = new Course("Films", 5, dept);
        Student s1 = new Student("Tommy", Student.Gender.MALE, null, dept);

        boolean expected = false;
        boolean result = s1.dropCourse(course);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void toSimplifiedString_normalStudent() {
        Department dept = new Department("Arts");
        Student s1 = new Student("Tommy", Student.Gender.MALE, null, dept);

        String expected = "S000002, Tommy, Arts";
        String result = s1.toSimplifiedString();

        Assertions.assertEquals(expected, result);
    }


}
