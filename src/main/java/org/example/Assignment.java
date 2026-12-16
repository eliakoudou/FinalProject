package org.example;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Getter
@Setter
@ToString
public class Assignment {
    private static int nextId = 0;
    private String assignmentId;
    private String assignmentName;
    private double weight;
    @ToString.Exclude
    private List<Integer> scores;

    public Assignment(String assignmentName, double weight) {
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.assignmentId = String.format("A%02d", nextId);
        nextId++;
        this.scores = new ArrayList<>();
    }

    /**
     * Calculates the average score of an assignment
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

    /**
     * Generates random scores for all students in an assignment
     */
    public void generateRandomScore() {
        Random random = new Random();

        for (int i = 0; i < scores.size(); i++) {
            int num = random.nextInt(0, 11);
            int score = switch (num) {
                case 0 -> random.nextInt(0, 60);
                case 1, 2 -> random.nextInt(60, 70);
                case 3, 4 -> random.nextInt(70, 80);
                case 5, 6, 7, 8 -> random.nextInt(80, 90);
                case 9, 10 -> random.nextInt(90, 101);
                default -> -1;

            };
            scores.set(i, score);
        }
    }
}
