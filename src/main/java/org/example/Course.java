package org.example;

import java.util.List;

public class Course {
    private static final int nextId = 0;
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudent;
    private List<Course> finalScores;


    /**
     * Checks if the sum of the weights of all assignments are valid
     *
     * @return true if they are valid, false if not
     */
    public boolean isAssignmentWeightValid() {
        double sum = 0;

        for (Assignment assignment : assignments) {
            double weight = assignment.getWeight();
            sum = weight + sum;
        }
        return Math.abs(sum - 100) < 0.001;
    }

    public boolean registerStudent(Student student) {
        if (registeredStudent.contains(student)) {
            return false;
        }
        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }
        registeredStudent.add(student);
        finalScores.add(null);
        return true;
    }
}