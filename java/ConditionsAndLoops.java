/**
 * Lesson 2: Conditionals and loops in Java.
 */
public class ConditionsAndLoops {
    public static void main(String[] args) {
        int score = 85;
        char grade;

        if (score >= 90) {
            grade = 'A';
        } else if (score >= 75) {
            grade = 'B';
        } else if (score >= 60) {
            grade = 'C';
        } else {
            grade = 'D';
        }

        System.out.println("Score " + score + " -> Grade " + grade);

        System.out.println("\nFor loop (1 to 5):");
        for (int i = 1; i <= 5; i++) {
            System.out.println("  Step " + i + ": square = " + (i * i));
        }

        System.out.println("\nWhile loop countdown:");
        int count = 3;
        while (count > 0) {
            System.out.println("  " + count + "...");
            count--;
        }
        System.out.println("  Go!");
    }
}
