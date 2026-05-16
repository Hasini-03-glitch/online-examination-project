import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println(" ONLINE EXAMINATION SYSTEM ");
        System.out.println("=================================");

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        Student student = new Student(name);

        Question q1 = new Question(
                "What is Java?",
                "Programming Language",
                "Browser",
                "Operating System",
                "Database",
                1
        );

        Question q2 = new Question(
                "Which keyword is used for inheritance?",
                "implement",
                "extends",
                "inherits",
                "super",
                2
        );

        Question q3 = new Question(
                "Which package is used for Scanner?",
                "java.io",
                "java.net",
                "java.util",
                "java.sql",
                3
        );

        Question[] questions = {q1, q2, q3};

        for (int i = 0; i < questions.length; i++) {

            System.out.println("\nQuestion " + (i + 1));

            questions[i].displayQuestion();

            System.out.print("Enter Your Answer: ");
            int answer = sc.nextInt();

            if (answer == questions[i].correctAnswer) {
                student.score++;
            }
        }

        System.out.println("\n=================================");
        System.out.println(" EXAM COMPLETED ");
        System.out.println("=================================");

        System.out.println("Student Name : " + student.name);
        System.out.println("Total Score  : " + student.score + "/" + questions.length);

        if (student.score >= 2) {
            System.out.println("Result : PASS");
        } else {
            System.out.println("Result : FAIL");
        }

        sc.close();
    }
}