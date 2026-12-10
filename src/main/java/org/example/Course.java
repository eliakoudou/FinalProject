package org.example;

import java.util.List;

public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    List<Student> registeredStudents;
    private static int nextId = 0;
}
