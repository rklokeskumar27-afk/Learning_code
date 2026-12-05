# Lesson 3: Functions, Lists, and Dictionaries


def greet(person: str) -> str:
    """Return a greeting message for the given person."""
    return f"Welcome to Python, {person}!"


def average(numbers: list[int | float]) -> float:
    """Calculate the arithmetic mean of a non-empty list of numbers."""
    return sum(numbers) / len(numbers)


print(greet("Lokesh"))

marks = [88, 92, 79, 95]
marks.append(86)
print(f"Marks: {marks}")
print(f"Average: {average(marks):.2f}")

student = {
    "name": "Lokesh",
    "languages": ["Python", "Java"],
    "active": True,
}
print(f"Student profile: {student['name']} -> {', '.join(student['languages'])}")
