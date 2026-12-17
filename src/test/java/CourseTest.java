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
    void registerStudent_normalStudent() {
        Department dept = new Department("science");
        Course course = new Course("biology", 7, dept);
        course.addAssignment("Exam2", 40);
        Student s1 = new Student("Chloe", Student.Gender.FEMALE,null,dept);

        boolean expected = true;
        boolean result = course.registerStudent(s1);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void registerStudent_sameStudentTwice() {
        Department dept = new Department("Arts");
        Course course = new Course("Films", 5, dept);
        Student s1 = new Student("Tommy", Student.Gender.MALE, null, dept);

        course.registerStudent(s1);

        boolean expected = false;
        boolean result = course.registerStudent(s1);

        Assertions.assertEquals(expected, result);
    }

    @Test
    void calcStudentAvg_normalNumbers() {
        Department dept = new Department("Arts");
        Course course = new Course("Films", 5, dept);
        Student s1 = new Student("Tommy", Student.Gender.MALE, null, dept);
        course.registerStudent(s1);

        course.addAssignment("Exam1", 40);
        course.addAssignment("Exam2", 60);


        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, 90);

        int[] expected = {86};
        int[] result = course.calcStudentsAverage();

        Assertions.assertArrayEquals(expected, result);
    }

    @Test
    void calcStudentAvg_normalNumbersWithNull() {
        Department dept = new Department("Arts");
        Course course = new Course("Films", 5, dept);
        Student s1 = new Student("Tommy", Student.Gender.MALE, null, dept);
        course.registerStudent(s1);
        course.addAssignment("Exam1", 40);
        course.addAssignment("Exam2", 60);



        course.getAssignments().get(0).getScores().set(0, 80);
        course.getAssignments().get(1).getScores().set(0, null);

        int[] expected = {32};
        int[] result = course.calcStudentsAverage();

        Assertions.assertArrayEquals(expected, result);
    }
    @Test
    void toSimplifiedString() {
        Department dept = new Department("Arts");
        Course course = new Course("Films", 5, dept);
        Student s1 = new Student("Tommy", Student.Gender.MALE, null, dept);

        String expected = course.getCourseId() + ", Films, 5.0, Arts";
        String result = course.toSimplifiedString();

        Assertions.assertEquals(expected, result);
    }
}
