package org.example;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class LinePadder {
    private static final String LOREM_IPSUM =
            "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. " +
                    "Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. " +
                    "Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur. " +
                    "Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim id est laborum.";

    private static final int TARGET_LENGTH = 4000;

    public static void main(String[] args) throws IOException {
        Path inputPath = Paths.get("data/sample_concerns.txt");
        Path outputDir = Paths.get("data/output");
        Path outputPath = outputDir.resolve("padded_concerns.txt");

        Files.createDirectories(outputDir);

        try (BufferedReader reader = Files.newBufferedReader(inputPath);
             BufferedWriter writer = Files.newBufferedWriter(outputPath)) {

            String line;
            boolean firstLine = true;
            while ((line = reader.readLine()) != null) {
                // Skip empty lines from the original file
                if (line.trim().isEmpty()) {
                    continue;
                }

                // Add a blank separator line between entries
                if (!firstLine) {
                    writer.newLine();
                }

                writer.write(padToLength(line));
                writer.newLine();
                firstLine = false;
            }
        }

        System.out.println("Done. Output written to: " + outputPath.toAbsolutePath());
    }

    private static String padToLength(String line) {
        if (line.length() >= TARGET_LENGTH) {
            return line.substring(0, TARGET_LENGTH);
        }

        StringBuilder sb = new StringBuilder(line);
        while (sb.length() < TARGET_LENGTH) {
            int remaining = TARGET_LENGTH - sb.length();
            if (remaining >= LOREM_IPSUM.length()) {
                sb.append(LOREM_IPSUM);
            } else {
                sb.append(LOREM_IPSUM, 0, remaining);
            }
        }

        return sb.toString();
    }
}