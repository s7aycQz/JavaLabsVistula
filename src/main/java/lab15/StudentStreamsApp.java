package lab15;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.MalformedInputException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.OptionalDouble;

public class StudentStreamsApp {

    public static ArrayList<Student> loadStudentsFromFile(String filePath) throws IOException {
        ArrayList<Student> students = new ArrayList<>();
        Path path = Paths.get(filePath);

        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_16LE);

        for (String line : lines) {
            // Strip BOM if present and trim whitespace
            String trimmed = line.replace("\uFEFF", "").trim();
            if (trimmed.isEmpty()) {
                continue;
            }

            // Split by comma, semicolon, or tab first; if one column, split by 2+ spaces or whitespace
            String[] tokens = trimmed.split("[,;\\t]+");
            if (tokens.length < 2) {
                tokens = trimmed.split("\\s{2,}");
            }
            if (tokens.length < 2) {
                tokens = trimmed.split("\\s+");
            }

            List<String> cleaned = new ArrayList<>();
            for (String token : tokens) {
                String c = token.trim();
                if (!c.isEmpty()) {
                    cleaned.add(c);
                }
            }

            if (cleaned.size() < 3) {
                continue;
            }

            // Find the numeric score token (supports comma or dot decimals, e.g., 4,5 or 4.5)
            int scoreIndex = -1;
            double score = 0.0;
            for (int i = cleaned.size() - 1; i >= 0; i--) {
                String candidate = cleaned.get(i).replace(',', '.');
                try {
                    score = Double.parseDouble(candidate);
                    scoreIndex = i;
                    break;
                } catch (NumberFormatException ignored) {
                    // Not a numeric score token; keep searching
                }
            }

            if (scoreIndex >= 2) {
                String name = cleaned.get(0);
                String surname = String.join(" ", cleaned.subList(1, scoreIndex));
                students.add(new Student(name, surname, score));
            }
        }

        return students;
    }
    public static void main(String[] args) {
        String fileName = "studentsEN.txt";

        try {
            ArrayList<Student> students = loadStudentsFromFile(fileName);

            // Stream 1: Find students with a grade of 5 and print them on the console
            System.out.println("--- Students with a grade of 5 ---");
            students.stream()
                    .filter(s -> Double.compare(s.getScore(), 5.0) == 0)
                    .forEach(System.out::println);

            // Stream 2: Calculate the average of all students' grades
            OptionalDouble averageScore = students.stream()
                    .mapToDouble(Student::getScore)
                    .average();

            System.out.println("\n--- Average Grade ---");
            if (averageScore.isPresent()) {
                System.out.printf("Average score: %.2f%n", averageScore.getAsDouble());
            } else {
                System.out.println("No students found to calculate average.");
            }

            // Stream 3: Calculate how many students have a grade of 5
            long countGradeFive = students.stream()
                    .filter(s -> Double.compare(s.getScore(), 5.0) == 0)
                    .count();

            System.out.println("\n--- Count of Grade 5 ---");
            System.out.println("Number of students with grade 5: " + countGradeFive);

        } catch (IOException e) {
            System.err.println("Could not read '" + fileName + "'. Make sure it is in the project root.");
            System.err.println(e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Error parsing a student's score as a number.");
            System.err.println(e.getMessage());
        }
    }
}