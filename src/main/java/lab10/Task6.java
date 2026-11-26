package lab10;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the first three digits of your bank account: ");
        String bankPrefix = scanner.nextLine().trim();

        if (!bankPrefix.matches("\\d{3}")) {
            System.out.println("Invalid input. Please enter exactly 3 digits.");
            return;
        }

        String urlString = "https://ewib.nbp.pl/plewibnra?dokNazwa=plewibnra.txt";

        try {
            URL url = URI.create(urlString).toURL();
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(url.openStream(), Charset.forName("Windows-1250")))) {

                String line;
                boolean found = false;

                while ((line = reader.readLine()) != null) {
                    String[] columns = line.split("\t");

                    if (columns.length >= 2 && columns[0].trim().startsWith(bankPrefix)) {
                        String abbreviatedNumber = columns[0].trim();
                        String bankName = columns[1].trim();

                        System.out.println("Abbreviated bank number: " + abbreviatedNumber);
                        System.out.println("Bank name: " + bankName);
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("No bank found matching the prefix: " + bankPrefix);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading data from NBP: " + e.getMessage());
        }
    }
}