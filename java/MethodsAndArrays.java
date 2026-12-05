import java.util.ArrayList;
import java.util.List;

/**
 * Lesson 3: Methods, arrays, and lists in Java.
 */
public class MethodsAndArrays {
    public static String greet(String person) {
        return "Welcome to Java, " + person + "!";
    }

    public static double average(List<Integer> numbers) {
        int total = 0;
        for (int n : numbers) {
            total += n;
        }
        return (double) total / numbers.size();
    }

    public static void main(String[] args) {
        System.out.println(greet("Lokesh"));

        String[] languages = {"Java", "Python", "C++"};
        System.out.println("Languages count: " + languages.length);

        List<Integer> marks = new ArrayList<>(List.of(88, 92, 79, 95));
        marks.add(86);
        System.out.println("Marks: " + marks);
        System.out.printf("Average: %.2f%n", average(marks));
    }
}
