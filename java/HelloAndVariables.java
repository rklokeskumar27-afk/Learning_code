/**
 * Lesson 1: Printing, variables, and basic arithmetic in Java.
 */
public class HelloAndVariables {
    public static void main(String[] args) {
        String name = "Lokesh";
        int age = 20;
        double heightMeters = 1.75;
        boolean isLearning = true;

        System.out.println("Hello, World!");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Height: " + heightMeters + "m");
        System.out.println("Learning coding: " + isLearning);

        int a = 15;
        int b = 4;
        System.out.println(a + " + " + b + " = " + (a + b));
        System.out.println(a + " - " + b + " = " + (a - b));
        System.out.println(a + " * " + b + " = " + (a * b));
        System.out.println(a + " / " + b + " = " + (a / b) + " (integer division)");
        System.out.println(a + " / " + (double) b + " = " + (a / (double) b) + " (decimal division)");
        System.out.println(a + " % " + b + " = " + (a % b));
    }
}
