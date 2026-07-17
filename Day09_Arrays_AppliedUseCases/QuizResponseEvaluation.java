import java.util.Scanner;

public class QuizResponseEvaluation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 10;
        char[] answerKey = new char[n];
        char[] responses = new char[n];

        System.out.println("Enter answer key (10 letters, one at a time):");
        for (int i = 0; i < n; i++) {
            System.out.print("Q" + (i + 1) + ": ");
            answerKey[i] = sc.next().charAt(0);
        }

        System.out.println("Enter student responses (use X for unattempted):");
        for (int i = 0; i < n; i++) {
            System.out.print("Q" + (i + 1) + ": ");
            responses[i] = sc.next().charAt(0);
        }

        int correct = 0, incorrect = 0, unattempted = 0;
        for (int i = 0; i < n; i++) {
            if (responses[i] == 'X') {
                unattempted++;
            } else if (responses[i] == answerKey[i]) {
                correct++;
            } else {
                incorrect++;
            }
        }

        System.out.println("\nQUIZ RESULT");
        System.out.println("Correct Answers: " + correct);
        System.out.println("Incorrect Answers: " + incorrect);
        System.out.println("Unattempted: " + unattempted);

        sc.close();
    }
}
