package org.example;

import java.util.ArrayList;
import java.util.List;

public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private List<Integer> scores;

    private static int nextId = 0;

    public Assignment(String assignmentName, double weight) {
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.assignmentId = String.format("A%02d", nextId);
        nextId++;
        this.scores = new ArrayList<>();
    }

    /**
     * Calculates the average score of an assignment
     *
     * @return the average score of an assignment
     */
    public double calcAssignmentAvg() {
        int sum = 0;
        int count = 0;

        for (Integer score : scores) {
            if (score == null) {
                continue;
            }
            sum += score;
            count++;
        }

        if (count == 0) {
            return 0;
        }
        return (double) sum / count;
    }

    public void generateRandomsScore() {
        
    }
}
