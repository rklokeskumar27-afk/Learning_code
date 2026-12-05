# Lesson 2: Conditionals and Loops

score = 85

if score >= 90:
    grade = "A"
elif score >= 75:
    grade = "B"
elif score >= 60:
    grade = "C"
else:
    grade = "D"

print(f"Score {score} -> Grade {grade}")

print("\nFor loop (1 to 5):")
for i in range(1, 6):
    print(f"  Step {i}: square = {i * i}")

print("\nWhile loop countdown:")
count = 3
while count > 0:
    print(f"  {count}...")
    count -= 1
print("  Go!")
