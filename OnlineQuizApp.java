import java.util.*;

class Question {
    String question;
    String[] options;
    int correctAnswer;

    Question(String question, String[] options, int correctAnswer) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }
}

public class OnlineQuizApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<Question> quiz = new ArrayList<>();

        // Add Questions
        quiz.add(new Question(
                "Which language is used for Android development?",
                new String[]{"Java", "Python", "C++", "Ruby"}, 1));

        quiz.add(new Question(
                "Which company developed Java?",
                new String[]{"Microsoft", "Sun Microsystems", "Google", "Apple"}, 2));

        quiz.add(new Question(
                "Which keyword is used to inherit a class in Java?",
                new String[]{"implements", "extends", "inherits", "super"}, 2));

        quiz.add(new Question(
                "Which data structure uses FIFO?",
                new String[]{"Stack", "Queue", "Tree", "Graph"}, 2));

        quiz.add(new Question(
                "Which method is entry point of Java program?",
                new String[]{"start()", "main()", "run()", "init()"}, 2));

        int score = 0;

        System.out.println("===== Online Quiz App =====");

        for (int i = 0; i < quiz.size(); i++) {
            Question q = quiz.get(i);

            System.out.println("\nQ" + (i + 1) + ": " + q.question);

            for (int j = 0; j < q.options.length; j++) {
                System.out.println((j + 1) + ". " + q.options[j]);
            }

            System.out.print("Enter your answer (1-4): ");
            int answer = sc.nextInt();

            if (answer == q.correctAnswer) {
                score++;
                System.out.println("Correct ✅");
            } else {
                System.out.println("Wrong ❌");
            }
        }

        // Result
        System.out.println("\n===== RESULT =====");
        System.out.println("Total Questions: " + quiz.size());
        System.out.println("Your Score: " + score);

        double percentage = (score * 100.0) / quiz.size();
        System.out.println("Percentage: " + percentage + "%");

        if (percentage >= 60) {
            System.out.println("Result: PASS 🎉");
        } else {
            System.out.println("Result: FAIL 😢");
        }

        sc.close();
    }
}