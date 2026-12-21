package gr.aueb.cf.ch9;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Διαβαζη και επεξεργαζεται τα περιεχομενα ενος αρχειου κειμενου
 */
public class ReadFilesApp {
    public static void main(String[] args) {
        try {
            Path path = Path.of("C:/tmp/students.txt");
            String[] lines = Files.readAllLines(path, StandardCharsets.UTF_8).toArray(new String[0]);

            for (String line : lines) {
                String[] tokens = line.split(" +");
                String firstname = tokens[0];
                String lastname = tokens[1];
                System.out.printf("Firstname: %s, Lastname: %S\n", firstname, lastname);
                for (int i = 2; i < tokens.length; i++) {
                    System.out.printf("%s ", tokens[i]);
                }
                System.out.println();
            }
        } catch (IOException e) {
            System.err.println("An occerred while reading the file: " + e.getMessage());
        }
    }
}
