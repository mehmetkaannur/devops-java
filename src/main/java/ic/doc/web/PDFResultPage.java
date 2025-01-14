package ic.doc.web;

import javax.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class PDFResultPage implements Page {

    private final String query;
    private final String answer;

    public PDFResultPage(String query, String answer) {
        this.query = query;
        this.answer = answer;
    }

    public void writeTo(HttpServletResponse resp) throws IOException {
        resp.setContentType("application/pdf");

        Path tempDir = Files.createTempDirectory("pandoc");
        File inputFile = new File(tempDir.toFile(), "input.md");
        File outputFile = new File(tempDir.toFile(), "output.pdf");

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(inputFile))) {
            String markdownContent = new MDResultPage(query, answer).generateMarkdown();
            writer.write(markdownContent);
        }

        ProcessBuilder processBuilder = new ProcessBuilder();
        processBuilder.command(
            "pandoc",
            inputFile.getAbsolutePath(), // Input Markdown file
            "-o", outputFile.getAbsolutePath() // Output PDF file
        );
        processBuilder.directory(tempDir.toFile()); // Set working directory to /tmp

        // Start the process
        Process process = processBuilder.start();
        int exitCode;
        try {
            exitCode = process.waitFor();
        } catch (InterruptedException e) {
            e.printStackTrace();
            return;
        }

        if (exitCode != 0) {
            // Read error stream if pandoc fails
            try (BufferedReader errorReader = new BufferedReader(
                    new InputStreamReader(process.getErrorStream()))) {
                String line;
                StringBuilder errorOutput = new StringBuilder();
                while ((line = errorReader.readLine()) != null) {
                    errorOutput.append(line).append("\n");
                }
                throw new IOException("Pandoc failed: " + errorOutput.toString());
            }
        }

        // Read the generated PDF and write it to the HTTP response
        try (InputStream pdfInputStream = new FileInputStream(outputFile);
             OutputStream outputStream = resp.getOutputStream()) {
            byte[] buffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = pdfInputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
        } finally {
            // Clean up temporary files
            inputFile.delete();
            outputFile.delete();
            tempDir.toFile().delete();
        }
    }
}
