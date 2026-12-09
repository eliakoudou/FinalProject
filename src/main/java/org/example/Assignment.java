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

}
