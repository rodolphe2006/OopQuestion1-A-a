package com.mycompany.coursework;

import java.util.Scanner;

public class CourseWork {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int score;

        // keep asking until score is a valid INTEGER between 0 and 100
        while (true) {
            try {
                System.out.println("enter your grade out of 100:");
                score = scanner.nextInt();

                if (score < 0 || score > 100) {
                    System.out.println("Score must be between 0 and 100.");
                    continue;
                }
                break; // valid input
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter an integer number.");
                scanner.next(); 
            }
        }

        if (80 <= score && score <= 100) {
            System.out.print("score:" + score + " | grade: 1 | remark: D1");
        }
        else if (75 <= score && score <= 79) {
            System.out.print("score:" + score + " | grade: 2 | remark: D2");
        }
        else if (66 <= score && score <= 74) {
            System.out.print("score:" + score + " | grade: 3 | remark: C3");
        }
        else if (60 <= score && score <= 65) {
            System.out.print("score:" + score + " | grade: 4 | remark: C4");
        }
        else if (50 <= score && score <= 59) {
            System.out.print("score:" + score + " | grade: 5 | remark: C5");
        }
        else if (45 <= score && score <= 49) {
            System.out.print("score:" + score + " | grade: 6 | remark: C6");
        }
        else if (35 <= score && score <= 44) {
            System.out.print("score:" + score + " | grade: 7 | remark: P7");
        }
        else if (30 <= score && score <= 34) {
            System.out.print("score:" + score + " | grade: 8 | remark: P8");
        }
        else {
            System.out.print("score:" + score + " | grade: 9 | remark: F");
        }

        scanner.close();
    }
}
