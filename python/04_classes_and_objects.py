# Lesson 4: Classes and Objects


class Learner:
    """Represents a student practicing programming topics."""

    def __init__(self, name: str, topic: str) -> None:
        self.name = name
        self.topic = topic
        self.lessons_completed = 0

    def complete_lesson(self) -> None:
        self.lessons_completed += 1
        print(f"{self.name} completed a {self.topic} lesson (total: {self.lessons_completed}).")


learner = Learner("Lokesh", "Python")
learner.complete_lesson()
learner.complete_lesson()
