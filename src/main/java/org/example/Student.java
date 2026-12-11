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
}
