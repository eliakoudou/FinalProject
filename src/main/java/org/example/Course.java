package org.example;

import java.util.List;

public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private static int nextId = 0;

    /**
     * Checks if the sum of the weights of all assignments are valid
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

}
