# Task 5 – Student Report Card Generator

A Java-based Student Report Card Generator developed as part of the Ascent Labs Java Programming Internship.

## Description

This project reads student names and marks from a text file, calculates their percentages, assigns grades, and generates a detailed report in a separate output file.

It also provides class statistics, identifies the topper, and handles invalid records and file-related errors.

## Features

- Reads multiple student records from `students.txt`.
- Calculates student percentages automatically.
- Assigns grades based on percentage.
- Validates student names, marks, and maximum marks.
- Handles invalid records and incorrect input formats.
- Generates a formatted report in `report.txt`.
- Calculates the class average percentage.
- Displays total, passed, and failed students.
- Identifies the class topper.
- Generates grade-wise student statistics.
- Handles missing files and other file-related exceptions.

## Grade Criteria

| Percentage | Grade |
|---|---|
| 90% and above | A+ |
| 80% – 89% | A |
| 70% – 79% | B |
| 60% – 69% | C |
| 50% – 59% | D |
| Below 50% | F |

## Input Format

Student records are stored in `students.txt`.

Example:

```text
Himanshu, 92, 100
Ayush, 85, 100
Aman, 76, 100
```

Format: `Name, Obtained Marks, Maximum Marks`

## Output

The program generates `report.txt`, containing:

- Student-wise marks, percentages, and grades.
- Class average and overall statistics.
- Pass/fail summary.
- Class topper details.
- Grade-wise student count.
- Number of successfully processed records.

## Technologies Used

- Java
- File Handling (`BufferedReader`, `BufferedWriter`)
- Java NIO (`Path`, `Files`)
- ArrayList
- LinkedHashMap
- Exception Handling
- Input Validation

## Challenges Faced

Handling invalid student records and file-related errors was one of the main challenges. I also worked on processing multiple student records, calculating class statistics, and generating a properly formatted report.

## Learning Outcome

This task helped me understand file handling in Java and how to process data stored in external files. I also gained practical experience with exception handling, collections, input validation, and generating structured reports.

## How to Run

1. Create a file named `students.txt`.
2. Add student records using the specified input format.
3. Compile the program:

```bash
javac Main.java
```

4. Run the program:

```bash
java Main
```

5. Open `report.txt` to view the generated report.

## Internship Details

**Organization:** Ascent Labs

**Program:** Java Programming Internship

**Task:** Task 5 – Student Report Card Generator
