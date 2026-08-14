import java.util.Scanner;

public class QuizApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int score = 0;

        System.out.println("===== JAVA QUIZ =====");

        // Question 1
        System.out.println("\n1. Which keyword is used to create a class in Java?");
        System.out.println("A. function");
        System.out.println("B. class");
        System.out.println("C. create");
        System.out.println("D. new");

        System.out.print("Enter your answer: ");
        char answer = sc.next().toUpperCase().charAt(0);

        if (answer == 'B') {
            score++;
        }

        // Question 2
        System.out.println("\n2. Which method is the starting point of a Java program?");
        System.out.println("A. start()");
        System.out.println("B. run()");
        System.out.println("C. main()");
        System.out.println("D. begin()");

        System.out.print("Enter your answer: ");
        answer = sc.next().toUpperCase().charAt(0);

        if (answer == 'C') {
            score++;
        }

        // Question 3
        System.out.println("\n3. Which data type is used to store whole numbers?");
        System.out.println("A. double");
        System.out.println("B. String");
        System.out.println("C. boolean");
        System.out.println("D. int");

        System.out.print("Enter your answer: ");
        answer = sc.next().toUpperCase().charAt(0);

        if (answer == 'D') {
            score++;
        }

        // Question 4
        System.out.println("\n4. Which symbol is used to end a statement in Java?");
        System.out.println("A. .");
        System.out.println("B. :");
        System.out.println("C. ;");
        System.out.println("D. ,");

        System.out.print("Enter your answer: ");
        answer = sc.next().toUpperCase().charAt(0);

        if (answer == 'C') {
            score++;
        }

        // Question 5
        System.out.println("\n5. Which keyword is used to create an object?");
        System.out.println("A. object");
        System.out.println("B. new");
        System.out.println("C. class");
        System.out.println("D. create");

        System.out.print("Enter your answer: ");
        answer = sc.next().toUpperCase().charAt(0);

        if (answer == 'B') {
            score++;
        }

        // Final Result
        System.out.println("\n===== QUIZ RESULT =====");
        System.out.println("Your score: " + score + "/5");

        if (score == 5) {
            System.out.println("Excellent!");
        } else if (score >= 3) {
            System.out.println("Good job!");
        } else {
            System.out.println("Keep practicing!");
        }

        sc.close();
    }
}

