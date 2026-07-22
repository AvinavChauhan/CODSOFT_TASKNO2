package org.example.Task2;

import java.io.PrintStream;
import java.util.InputMismatchException;
import java.util.Scanner;

public class StudnetGradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter number of subjects: ");
            int n = sc.nextInt();
            if (n <= 0) {
                System.out.println("Number of subjects must be positive.");
                return;
            }

            double total = 0.0;
            for (int i = 1; i <= n; i++) {
                double mark = -1;
                while (mark < 0 || mark > 100) {
                    System.out.printf("Enter marks for subject %d (0-100): ", i);
                    try {
                        mark = sc.nextDouble();
                        if (mark < 0 || mark > 100) {
                            System.out.println("Please enter a value between 0 and 100.");
                        }
                    } catch (InputMismatchException ex) {
                        System.out.println("Invalid input. Enter numeric marks.");
                        sc.next();
                    }
                }
                total += mark;
            }

            double average = total / n;
            String grade = calculateGrade(average);

            System.out.println("\nResult Summary:");
            System.out.printf("Total Marks = %.2f out of %.2f\n", total, n * 100.0);
            System.out.printf("Average Percentage = %.2f%%\n", average);
            System.out.printf("Grade = %s\n", grade);
        } finally {
            sc.close();
        }
    }

    private static String calculateGrade(double avg) {
        if (avg >= 90) return "A";
        if (avg >= 80) return "B";
        if (avg >= 70) return "C";
        if (avg >= 60) return "D";
        if (avg >= 50) return "E";
        return "F";
    }
}
