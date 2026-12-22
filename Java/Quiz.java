
import java.util.Scanner;

class Quiz {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] questions = {
            // LEVEL 1
            "Who developed Java?",
            "Which is not a Java keyword?",
            "Which method is the starting point of Java?",
            "Which data type stores decimal values?",
            "Which loop executes at least once?",

            // LEVEL 2
            "Which keyword creates an object?",
            "Which operator checks equality?",
            "Which concept supports code reusability?",
            "Which is the parent class of all Java classes?",
            "Which keyword is used for inheritance?",

            // LEVEL 3
            "Which collection stores unique elements?",
            "Which keyword is used to handle exceptions?",
            "Which block always executes in exception handling?",
            "Which keyword prevents method overriding?",
            "Which package contains Scanner class?",

            // LEVEL 4
            "Which concept allows multiple methods with same name?",
            "Which keyword refers to the current object?",
            "Which access modifier provides the widest access?",
            "Which interface is used to sort objects?",
            "Which keyword is used to implement an interface?"
        };

        String[][] options = {
            {"A. James Gosling", "B. Dennis Ritchie", "C. Bjarne", "D. Guido"},
            {"A. class", "B. static", "C. main", "D. int"},
            {"A. start()", "B. main()", "C. run()", "D. execute()"},
            {"A. int", "B. char", "C. float", "D. boolean"},
            {"A. for", "B. while", "C. do-while", "D. foreach"},

            {"A. class", "B. new", "C. static", "D. void"},
            {"A. =", "B. +", "C. ==", "D. &&"},
            {"A. Inheritance", "B. Looping", "C. Variables", "D. Comments"},
            {"A. String", "B. Object", "C. Scanner", "D. System"},
            {"A. this", "B. super", "C. extends", "D. implements"},

            {"A. List", "B. Set", "C. ArrayList", "D. Queue"},
            {"A. try", "B. catch", "C. throw", "D. finally"},
            {"A. try", "B. catch", "C. finally", "D. throw"},
            {"A. static", "B. final", "C. public", "D. private"},
            {"A. java.io", "B. java.util", "C. java.net", "D. java.sql"},

            {"A. Overloading", "B. Inheritance", "C. Encapsulation", "D. Abstraction"},
            {"A. super", "B. this", "C. static", "D. final"},
            {"A. private", "B. protected", "C. public", "D. default"},
            {"A. Runnable", "B. Serializable", "C. Comparable", "D. Cloneable"},
            {"A. extends", "B. implements", "C. super", "D. this"}
        };

        char[] answers = {
            'A', 'C', 'B', 'C', 'C',
            'B', 'C', 'A', 'B', 'C',
            'B', 'C', 'C', 'B', 'B',
            'A', 'B', 'C', 'C', 'B'
        };

        int score = 0;
        int attempted = 0;
        boolean completed = true;

        System.out.println("================================");
        System.out.println("       JAVA QUIZ CHALLENGE");
        System.out.println("================================");

        // Four Levels
        for (int level = 0; level < 4; level++) {

            System.out.println("\n========== LEVEL " + (level + 1) + " ==========");

            // Five questions per level
            for (int i = level * 5; i < (level + 1) * 5; i++) {

                System.out.println("\n" + questions[i]);

                for (int j = 0; j < 4; j++) {
                    System.out.println(options[i][j]);
                }

                System.out.print("Enter your answer: ");

                char userAnswer = Character.toUpperCase(
                    sc.next().charAt(0)
                );

                attempted++;

                if (userAnswer == answers[i]) {
                    System.out.println("Correct Answer!");
                    score++;
                } else {
                    System.out.println("Wrong Answer!");
                }
            }

            // Level completed
            System.out.println("\n********************************");
            System.out.println("Successfully Completed Level "
                               + (level + 1) + "!");
            System.out.println("********************************");

            // Ask for next level
            if (level < 3) {

                System.out.println("\n1. Move to Next Level");
                System.out.println("2. Exit Quiz");

                System.out.print("Enter your choice: ");

                int choice = sc.nextInt();

                if (choice != 1) {
                    completed = false;
                    break;
                }
            }
        }

        // Final Result
        System.out.println("\n================================");
        System.out.println("          QUIZ RESULT");
        System.out.println("================================");

        System.out.println("Questions Attempted: " + attempted);
        System.out.println("Correct Answers: " + score);
        System.out.println("Wrong Answers: " + (attempted - score));

        double percentage = (score * 100.0) / attempted;

        System.out.println("Percentage: " + percentage + "%");

        if (completed) {
            System.out.println("\nCONGRATULATIONS!");
            System.out.println("You successfully completed");
            System.out.println("ALL 4 LEVELS OF JAVA QUIZ!");
        } else {
            System.out.println("\nQuiz Exited Successfully!");
        }

        sc.close();
    }
}
