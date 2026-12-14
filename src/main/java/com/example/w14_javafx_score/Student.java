package com.example.w14_javafx_score;

import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.DoubleProperty;

public class Student {
    private final StringProperty studentId;
    private final StringProperty name;
    private final DoubleProperty score;
    private final DoubleProperty average;
    private final StringProperty grade;

    public Student(String studentId, String name, double score) {
        this.studentId = new SimpleStringProperty(studentId);
        this.name = new SimpleStringProperty(name);
        this.score = new SimpleDoubleProperty(score);
        this.average = new SimpleDoubleProperty(score);
        this.grade = new SimpleStringProperty(toGrade(score));
    }

    private String toGrade(double s) {
        if (s >= 90) return "A";
        if (s >= 80) return "B";
        if (s >= 70) return "C";
        if (s >= 60) return "D";
        return "F";
    }

    public StringProperty studentIdProperty() { return studentId; }
    public StringProperty nameProperty() { return name; }
    public DoubleProperty scoreProperty() { return score; }
    public DoubleProperty averageProperty() { return average; }
    public StringProperty gradeProperty() { return grade; }
}
