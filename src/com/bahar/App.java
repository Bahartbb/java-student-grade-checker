package com.bahar;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        System.out.print("Enter grade: ");
        double grade = scanner.nextDouble();

        boolean passed = StudentService.isPassed(grade);
        String level = StudentService.getGradeLevel(grade);

        System.out.println("Student: " + name);
        System.out.println("Passed: " + passed);
        System.out.println("Grade Level: " + level);
    }
}