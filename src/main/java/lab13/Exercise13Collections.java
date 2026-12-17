package lab13;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Exercise13Collections {

    private static final String FILE_PATH = "employees.txt";

    public static void main(String[] args) {
        List<String> employeesFromFile = readEmployeesToList(FILE_PATH);

        if (employeesFromFile.isEmpty()) {
            System.out.println("No employees loaded. Check that '" + FILE_PATH + "' exists and is not empty.");
            return;
        }

        task1ArrayList(employeesFromFile);
        task2HashSet(employeesFromFile, "Peter Parker");
        task3TreeSet(employeesFromFile);

    }

    private static List<String> readEmployeesToList(String filePath) {
        List<String> employees = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String trimmed = line.trim();
                if (!trimmed.isEmpty()) {
                    employees.add(trimmed);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file '" + filePath + "': " + e.getMessage());
        }

        return employees;
    }

    private static void task1ArrayList(List<String> employees) {
        System.out.println("=== ArrayList ===");
        List<String> list = new ArrayList<>(employees);

        System.out.println("Collection size: " + list.size());

        System.out.println("\n1. Standard for loop:");
        for (int i = 0; i < list.size(); i++) {
            System.out.println("  [" + i + "] " + list.get(i));
        }

        System.out.println("\n2. For-each loop:");
        for (String employee : list) {
            System.out.println("  - " + employee);
        }

        System.out.println("\n3. Iterator:");
        Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()) {
            System.out.println("  * " + iterator.next());
        }
        System.out.println();
    }

    private static void task2HashSet(List<String> employees, String sampleEmployee) {
        System.out.println("=== HashSet (No Duplicates) ===");
        Set<String> uniqueEmployees = new HashSet<>(employees);

        System.out.println("Unique employees count: " + uniqueEmployees.size());
        for (String employee : uniqueEmployees) {
            System.out.println("  - " + employee);
        }

        boolean exists = uniqueEmployees.contains(sampleEmployee);
        System.out.println("Contains '" + sampleEmployee + "'? " + exists);
        System.out.println();
    }


    private static void task3TreeSet(List<String> employees) {
        System.out.println("=== TreeSet (Alphabetical Order) ===");
        Set<String> sortedUniqueEmployees = new TreeSet<>(employees);

        for (String employee : sortedUniqueEmployees) {
            System.out.println("  - " + employee);
        }
        System.out.println();
    }

}