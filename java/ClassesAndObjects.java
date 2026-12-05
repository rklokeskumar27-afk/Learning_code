/**
 * Lesson 4: Classes, constructors, and objects in Java.
 */
public class ClassesAndObjects {
    static class Learner {
        private final String name;
        private final String topic;
        private int lessonsCompleted;

        Learner(String name, String topic) {
            this.name = name;
            this.topic = topic;
            this.lessonsCompleted = 0;
        }

        void completeLesson() {
            lessonsCompleted++;
            System.out.println(name + " completed a " + topic + " lesson (total: " + lessonsCompleted + ").");
        }
    }

    public static void main(String[] args) {
        Learner learner = new Learner("Lokesh", "Java");
        learner.completeLesson();
        learner.completeLesson();
    }
}
