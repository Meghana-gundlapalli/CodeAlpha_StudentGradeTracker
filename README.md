# Student Grade Tracker (CodeAlpha Java Internship – Task 1)

A console-based Java application to input and manage student grades and view summary statistics.

## Features
- Add, update and remove students (IDs auto-generated)
- Grades validated to the range 0–100; letter grade (A–F) derived automatically
- Stores students in an `ArrayList`
- Summary report: all students, total count, **average**, **highest** and **lowest** score
- Input validation and clear error messages (no crashes on bad input)

## Structure
```
src/Student.java       – data model with validation
src/GradeTracker.java  – business logic (add/update/remove/statistics)
src/Main.java          – console menu
```

## Requirements
JDK 17 or newer.

## Build and run
```bash
javac -d out src/*.java
java -cp out Main
```

## Sample output
```
----------- SUMMARY REPORT -----------
ID   Name                 Grade    Letter
1    Asha                 88.50    B
2    Ravi                 72.00    C
--------------------------------------
Total students : 2
Average grade  : 80.25
Highest score  : 88.50 (Asha)
Lowest score   : 72.00 (Ravi)
```
