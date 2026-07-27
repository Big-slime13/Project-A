import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class HashLookup {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter MD5 Hash: ");
        String inputHash = scanner.nextLine().trim().toLowerCase();

        String fileName = "md5_hashes_500_table.txt";
        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = br.readLine()) != null) {

                line = line.trim();

                if (!line.startsWith("|"))
                    continue;

                if (line.contains("Plaintext"))
                    continue;

                String[] parts = line.split("\\|");

                if (parts.length >= 3) {

                    String plaintext = parts[1].trim();
                    String hash = parts[2].trim().toLowerCase();

                    if (hash.equals(inputHash)) {
                        System.out.println("Plaintext: " + plaintext);
                        found = true;
                        break;
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        if (!found) {
            System.out.println("No matching hash identified. Please try again.");
        }

        scanner.close();
    }
}