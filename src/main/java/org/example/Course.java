package org.example;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter

public class Course {
    private static final int nextId = 0;
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudent;
    private List<Course> finalScores;


    public Course(String courseName, double credits, Department department) {
        this.courseName = courseName;
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudent = new ArrayList<>();
        this.finalScores = new ArrayList<>();
    }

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

    /**
     * Adds a new assignment to the course
     *
     * @param assignmentName: the name of the assignment
     * @param weight:         the weight of the assignment
     * @return true, in all cases
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);

        for (int i = 0; i < registeredStudent.size(); i++) {
            assignment.getScores().add(null);
        }

        assignments.add(assignment);
        return true;
    }

    /**
     * Calculates the average of the weighted average score of a student
     * @return an int array of the averages
     */
    public int[] calcStudentsAverage() {
        int[] result = new int[registeredStudent.size()];

        for (int i = 0; i < registeredStudent.size(); i++) {
            double sum = 0;
            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);
                if (score == null) {
                    continue;
                }
                double weight = assignment.getWeight();
                sum += score * weight / 100;
            }
            result[i] = (int) Math.round(sum);
        }
        return result;

    }


}