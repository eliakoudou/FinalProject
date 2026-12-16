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

public class Course {
    private static int nextId = 0;
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private List<Integer> finalScores;

    public Course(String courseName, double credits, Department department) {
        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();
        this.courseId = String.format("C-%s-%02d", department.getDepartmentId(), nextId);
        nextId++;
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

    /**
     * Adds a student to the student list of the course
     * @param student: The student to register
     * @return true after registering the student , returns false if the student is already in the class
     */
    public boolean registerStudent(Student student) {
        if (registeredStudents.contains(student)) {
            return false;
        }

        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }

        registeredStudents.add(student);
        finalScores.add(null);
        return true;
    }

    /**
     * Adds a new assignment to the course
     *
     * @param assignmentName: the name of the assignment
     * @param weight: the weight of the assignment
     * @return true, in all cases
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);

        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }

        assignments.add(assignment);
        return true;
    }

    /**
     * Calculates the average of the weighted average score of a student
     *
     * @return an int array of the averages
     */
    public int[] calcStudentsAverage() {
        int[] result = new int[registeredStudents.size()];

        for (int i = 0; i < registeredStudents.size(); i++) {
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

    /**
     * Generates random scores for each assignment and student, and calculates the final score for each student.
     */
    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }

        int[] averages = calcStudentsAverage();
        for (int i = 0; i < averages.length; i++) {
            finalScores.set(i, averages[i]);
        }
    }

    /**
     * Displays the score of a course in a table, with the assignment averages and weighted average
     */
    public void displayScores() {
        System.out.printf("Course: %s(%s)\n", courseName, courseId);
        System.out.printf("%-20s", "");

        for (Assignment assignment : assignments) {
            String name = assignment.getAssignmentName();
            System.out.printf("%15s", name);
        }
        System.out.printf("%15s\n", "Final Score");
        for (int i = 0; i < registeredStudents.size(); i++) {
            System.out.printf("%-20s", registeredStudents.get(i).getStudentName());
            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);
                System.out.printf("%15s", score == null ? "-" : score );
            }
            Integer finalScore = finalScores.get(i);
            System.out.printf("%15s%n", finalScore == null ? "-" : finalScore);
        }
        System.out.printf("%-20s", "Average");
        for (Assignment assignment : assignments) {
            System.out.printf("%15.0f", assignment.calcAssignmentAvg());
        }
        System.out.println();
    }

    /**
     * Converts a course to a simple string with only the courseId, courseName, credits, and departmentName.
     * @return a string simple string with only the courseId, courseName, credits, and departmentName.
     */
    public String toSimplifiedString() {
        return String.format("%s, %s, %.1f, %s", courseId, courseName, credits, department == null ? "-" : department.getDepartmentName());
    }

    /**
     * Converts a course to a string that contains the courseId, the courseName, the credits, the departmentName the assignments and the registeredStudents's infos
     * @return a course to a string that contains the courseId, the courseName, the credits, the departmentName the assignments and the registeredStudents's infos
     */
    public String toString() {
        String result = "";
        result += toSimplifiedString() + "\n";

        result += "Assignments:" + assignments + "\n";

        result += "Students: \n";

        for (Student student : registeredStudents) {
            String registeredStudentInfo = student.toSimplifiedString();

            result = result + registeredStudentInfo + "\n";
        }
        result += "Assignment weights valid: " + isAssignmentWeightValid();

        return result;
    }

    public void setCourseName(String departmentName) {
            this.courseName = Util.toTitleCase(departmentName);
        }
}
