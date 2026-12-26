package Task5;

import java.io.*;
import java.nio.file.*;
import java.util.*;

class Student {
    private final String name;
    private final double marks, maxMarks, percentage;

    Student(String name, double marks, double maxMarks) {
        this.name = name;
        this.marks = marks;
        this.maxMarks = maxMarks;
        this.percentage = (marks / maxMarks) * 100;
    }

    String getName() {
        return name;
    }

    double getMarks() {
        return marks;
    }

    double getMaxMarks() {
        return maxMarks;
    }

    double getPercentage() {
        return percentage;
    }

    String getGrade() {
        if (percentage >= 90)
            return "A+";
        if (percentage >= 80)
            return "A";
        if (percentage >= 70)
            return "B";
        if (percentage >= 60)
            return "C";
        if (percentage >= 50)
            return "D";
        return "F";
    }
}

public class Taskk5 {
    private static Student parseStudent(String line) {
        String[] data = line.split(",", -1);

        if (data.length != 3)
            throw new IllegalArgumentException("Use: Name,Marks,MaxMarks");

        String name = data[0].trim();

        if (name.isEmpty())
            throw new IllegalArgumentException("Student name is missing.");

        double marks, maxMarks;

        try {
            marks = Double.parseDouble(data[1].trim());
            maxMarks = Double.parseDouble(data[2].trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Marks must be numbers.");
        }

        if (!Double.isFinite(marks) || !Double.isFinite(maxMarks))
            throw new IllegalArgumentException("Invalid marks.");

        if (maxMarks <= 0 || marks < 0 || marks > maxMarks)
            throw new IllegalArgumentException("Marks are outside the valid range.");

        return new Student(name, marks, maxMarks);
    }

    private static List<Student> readStudents(Path file, List<String> errors) throws IOException {
        List<Student> students = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(file)) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                if (line.isBlank())
                    continue;

                try {
                    students.add(parseStudent(line));
                } catch (IllegalArgumentException e) {
                    errors.add("Line " + lineNumber + ": " + e.getMessage());
                }
            }
        }
        return students;
    }

    private static void generateReport(List<Student> students, List<String> errors, Path output) throws IOException {
        List<Student> ranked = new ArrayList<>(students);
        ranked.sort((a, b) -> Double.compare(b.getPercentage(), a.getPercentage()));

        Map<String, Integer> grades = new LinkedHashMap<>();
        for (String grade : List.of("A+", "A", "B", "C", "D", "F"))
            grades.put(grade, 0);

        double total = 0;
        int passed = 0;

        try (BufferedWriter writer = Files.newBufferedWriter(output)) {
            writer.write("              STUDENT REPORT");
            writer.newLine();
            writer.write("--------------------------------------------------------------");
            writer.newLine();
            writer.write(String.format("%-20s %-12s %-12s %-12s %-8s",
                    "NAME", "MARKS", "MAX MARKS", "PERCENTAGE", "GRADE"));
            writer.newLine();
            writer.write("--------------------------------------------------------------");
            writer.newLine();

            for (Student s : ranked) {
                writer.write(String.format(Locale.US, "%-20s %-12.2f %-12.2f %-11.2f%% %-8s",
                        s.getName(), s.getMarks(), s.getMaxMarks(), s.getPercentage(), s.getGrade()));
                writer.newLine();

                total += s.getPercentage();
                grades.put(s.getGrade(), grades.get(s.getGrade()) + 1);

                if (s.getPercentage() >= 50)
                    passed++;
            }

            writer.newLine();
            writer.write("--------------- CLASS SUMMARY ---------------");
            writer.newLine();
            writer.write("Total Students : " + students.size());
            writer.newLine();

            if (!students.isEmpty()) {
                writer.write(String.format(Locale.US, "Class Average  : %.2f%%", total / students.size()));
                writer.newLine();
                writer.write("Passed         : " + passed);
                writer.newLine();
                writer.write("Failed         : " + (students.size() - passed));
                writer.newLine();
                writer.write("Topper         : " + ranked.get(0).getName());
                writer.newLine();
            } else {
                writer.write("No valid student records found.");
                writer.newLine();
            }

            writer.newLine();
            writer.write("--------------- GRADE SUMMARY ---------------");
            writer.newLine();

            for (String grade : grades.keySet()) {
                writer.write(grade + " : " + grades.get(grade) + " students");
                writer.newLine();
            }

            if (!errors.isEmpty()) {
                writer.newLine();
                writer.write("--------------- INVALID RECORDS ---------------");
                writer.newLine();

                for (String error : errors) {
                    writer.write(error);
                    writer.newLine();
                }
            }
        }
    }

    public static void main(String[] args) {
        Path input = Path.of("students.txt");
        Path output = Path.of("report.txt");
        List<String> errors = new ArrayList<>();

        if (!Files.exists(input)) {
            System.out.println("students.txt not found. Please add the input file.");
            return;
        }

        try {
            List<Student> students = readStudents(input, errors);
            generateReport(students, errors, output);

            System.out.println("Report generated!");
            System.out.println("Students processed: " + students.size());
            System.out.println("Invalid records: " + errors.size());
            System.out.println("Saved at: " + output.toAbsolutePath());

        } catch (IOException e) {
            System.out.println("Unable to process the files. Please check the file location.");
        }
    }
}
