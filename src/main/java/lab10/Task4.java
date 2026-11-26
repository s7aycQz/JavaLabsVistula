package lab10;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class Task4 {
    public static void main(String[] args) {
        String inputFile = "studentsEN.txt";
        String outputFile = "studentsGrade5.txt";

        try (
                BufferedReader reader = new BufferedReader(new FileReader(inputFile, StandardCharsets.UTF_16));
                BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile, StandardCharsets.UTF_8))
        ) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.trim().split("\\t");
                if (parts.length == 3 && parts[2].trim().equals("5")) {
                    writer.write(line);
                    writer.newLine();
                }
            }
            System.out.println("Filtered students saved to " + outputFile);
        } catch (IOException e) {
            System.out.println("Error processing files: " + e.getMessage());
        }
    }
}