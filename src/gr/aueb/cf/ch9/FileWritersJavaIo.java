package gr.aueb.cf.ch9;

import java.io.*;
import java.nio.charset.StandardCharsets;

/**
 * Demonstrates
 */
public class FileWritersJavaIo {
    public static void main(String[] args) {
        File file = new File("C:/tmp/file.txt");

        fileWriter(file);
        bufferedWriter(file);
        printWriter(file);
        printStream(file);
    }

    public static void fileWriter(File file) {
        try (FileWriter fw = new FileWriter(file, StandardCharsets.UTF_8, true)) {
            fw.write("Hello world");
            fw.flush();
        }catch (IOException e) {
            System.out.println("An error occurred while reading the file: " + e.getMessage());
        }
    }

    public static void bufferedWriter(File file) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file, StandardCharsets.UTF_8, true))) {
            bw.write("Hello world");
            bw.flush();
        } catch (IOException e) {
            System.out.println("An error occurred while reading the file: " + e.getMessage());
        }
    }

    public static void printWriter(File file) {
        try (PrintWriter pw = new PrintWriter(file, StandardCharsets.UTF_8)) {
            pw.write("Hello world");
            pw.flush();
        } catch (IOException e) {
            System.out.println("An error occurred while reading the file: " + e.getMessage());
        }
    }

    public static void printStream(File file) {
        try (PrintStream ps = new PrintStream(file, StandardCharsets.UTF_8)) {
            ps.println("Hello world");
            ps.flush();
        }catch (IOException e) {
            System.out.println("An error occurred while reading the file: " + e.getMessage());
        }
    }
}
