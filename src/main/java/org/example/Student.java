package org.example;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
@Getter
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

    public Student(String studentName, Address address, Gender gender, Department department) {
        this.address = address;
        this.gender = gender;
        this.registeredCourses = new ArrayList<>();
        this.department = department;
        this.studentName = studentName;
    }
    /**
     * Converts a course to a simple string with only the courseId, courseName, credits, and departmentName.
     * @return a string simple string with only the courseId, courseName, credits, and departmentName.
     */
    public String toSimplifiedString() {
        return String.format("%s, %s, %.1f, %s", studentId, studentName, department == null ? "-" : department.getDepartmentName());
    }

    public String toString() {
        String result = "";
        result += toSimplifiedString() + "\n";

        result += "Gender: " + gender + "\n";
        result += "Address " + address+ "\n";

        result += "Courses: \n";

        for (Course course : registeredCourses) {
            String registeredStudentInfo= course.getCourseId() + " " + course.getCourseName() + " " + department.getDepartmentName();

            result = result + registeredStudentInfo + "\n";
        }
        return result;
    }

}
}
