package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.example.util.Util;

import java.util.ArrayList;
import java.util.List;
@Getter
@Setter
@EqualsAndHashCode
public class Student {
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private List<Course> registeredCourses;
    private static int nextId = 0;

    public enum Gender{
        MALE, FEMALE;
    }

    public Student(String studentName,Gender gender, Address address, Department department) {
        this.address = address;
        this.gender = gender;
        this.registeredCourses = new ArrayList<>();
        this.department = department;
        this.studentName = Util.toTitleCase(studentName);

        this.studentId = String.format("S%06d", nextId);
        nextId++;
    }

    public boolean registerCourse(Course course) {
        if (registeredCourses.contains(course)) {
            return false;
        }
        registeredCourses.add(course);
        course.registerStudent(this);

        return true;
    }

    /**
     *  Checks if a student is in a course, then removes the student if there is one
     * @param course: The course
     * @return true if the student is in the course in order to remove, false if the student was not in the course to begin with
     */
    public boolean dropCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            return false;
        }
        registeredCourses.remove(course);
        course.getRegisteredStudents().remove(this);
        return true;
    }

    /**
     * Converts a course to a simple string with only studentId, the studentName, and departmentName
     * @return a string simple with only the studentId, the studentName, and departmentName
     */
    public String toSimplifiedString() {
        return String.format("%s, %s, %s", studentId, studentName, department == null ? "-" : department.getDepartmentName());
    }

    /**
     * Converts  a student to a string that contains the studentId, the studentName, the gender, the address and the department, and the registeredCourses
     * @return a string that contains the studentId, the studentName, the gender, the address and the department, and the registeredCourses
     */
    public String toString() {
        String result = "";
        result += toSimplifiedString() + "\n";

        result += "Gender: " + gender + "\n";
        result += "Address " + address+ "\n";

        result += "Courses: \n";

        for (Course course : registeredCourses) {
            String courseInfo = course.getCourseId() + " " + course.getCourseName() + " " + course.getDepartment();

            result = result + courseInfo + "\n";
        }
        return result;
    }

    public void studentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }
}


}

