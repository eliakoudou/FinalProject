import org.example.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import javax.security.auth.login.AccountException;

public class CourseTest {
    @Test
    void isAssignmentValid_validWeights() {
        Department dept = new Department("music");
        Course c1 = new Course("Music theory 101",2,dept);
        c1.addAssignment("Live singing", 70);
        c1.addAssignment("Composition", 30);

        boolean expected = true;
        boolean result = c1.isAssignmentWeightValid();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void isAssignmentValid_invalidWeights() {
        Department dept = new Department("music");
        Course c1 = new Course("Music theory 101", 2, dept);
        c1.addAssignment("Live singing", 100);
        c1.addAssignment("Composition", 30);

        boolean expected = false;
        boolean result = c1.isAssignmentWeightValid();

        Assertions.assertEquals(expected, result);
    }

    @Test
    void addAssignment_addsToList() {
        Department dept = new Department("computer science");
        Course course = new Course("programming", 3, dept);

        boolean expected = true;
        boolean result = course.addAssignment("Exam01", 40);
        Assertions.assertEquals(expected, result);

        int expectedSize = 1;
        int resultSize = course.getAssignments().size();
        Assertions.assertEquals(expectedSize, resultSize);
    }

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
        Student s1 = new Student("Tommy", Student.Gender.MALE,null,dept);

        s1.registerCourse(course);

        boolean expected = false;
        boolean result = s1.registerCourse(course);

        Assertions.assertEquals(expected, result);
    }

}
