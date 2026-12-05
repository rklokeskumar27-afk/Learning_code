# Lesson 1: Printing, Variables, and Basic Data Types

name = "Lokesh"
age = 20
height_meters = 1.75
is_learning = True

print("Hello, World!")
print(f"Name: {name} (type: {type(name).__name__})")
print(f"Age: {age} (type: {type(age).__name__})")
print(f"Height: {height_meters}m (type: {type(height_meters).__name__})")
print(f"Learning coding: {is_learning} (type: {type(is_learning).__name__})")

# Basic arithmetic
a = 15
b = 4
print(f"{a} + {b} = {a + b}")
print(f"{a} - {b} = {a - b}")
print(f"{a} * {b} = {a * b}")
print(f"{a} / {b} = {a / b}")
print(f"{a} // {b} = {a // b} (integer division)")
print(f"{a} % {b} = {a % b} (remainder)")
