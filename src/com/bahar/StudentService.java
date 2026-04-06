package com.bahar;

public class StudentService {

    public static boolean isPassed(double grade) {
        return grade < 2.0;
    }

    public static String getGradeLevel(double grade) {
        if (grade <= 1.5) {
            return "A";
        } else if (grade <= 2.5) {
            return "B";
        } else if (grade <= 3.5) {
            return "C";
        } else {
            return "F";
        }
    }
}