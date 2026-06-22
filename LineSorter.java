/**
 * CS 251 LAB 6 - Sorting Lines in a File
 * Implement the methods to read all the lines from the first file, sort them
 * by length, and write them to the second file.
 * Student name: Enrique Mendoza.
 */
import java.io.*;
import java.util.*;

public class LineSorter {
    public static void main(String[] args) {
        // Checking the correct number of arguments
        if (args.length != 2) {
            System.err.println("You are not giving the two files to execute");
            System.exit(1);
        }
        //Extract input and output file names from command line arguments
        String inputFile = args[0];
        String outputFile = args[1];
        // Create a list to store non-ignored lines and a counter for
        // ignored lines
        List<String> lines = new ArrayList<>();
        int ignoredLines = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile))) {
            //Read each line from the input file
            String line;
            while ((line = reader.readLine()) != null) {
                //Ignore the lines starting with %
                if (!line.startsWith("%")) {
                    lines.add(line); // Add non-ignored lines to the list
                } else {
                    ignoredLines++; // Increment counter for ignored lines
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.exit(1);
        }

        // Sort lines by length and alphabetical order
        Collections.sort(lines, (a, b) -> {
            //Sort by length
            int lengthCompare = Integer.compare(b.length(), a.length());
            //Sort in alphabetical order if lengths are equal
            if (lengthCompare != 0) {
                return lengthCompare;
            }
            return a.compareTo(b);
        });

        // Write sorted lines to output file
        try (PrintWriter writer = new PrintWriter(new FileWriter(outputFile))) {
            for (String line : lines) {
                writer.println(line);
            }
            // Write number of ignored lines
            writer.println("ignored: " + ignoredLines);
            if (!lines.isEmpty()) {
                // Write length of longest line
                writer.println("longest: " + lines.get(0).length());
                // Write length of shortest line
                writer.println("shortest: " + lines.get(lines.size() - 1).length());
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.exit(1);
        }
    }
}
