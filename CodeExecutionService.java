package com.example.demo.service;

import com.example.demo.model.CodeResponse;
import org.springframework.stereotype.Service;

import java.io.*;
import java.nio.file.Files;

@Service
public class CodeExecutionService {

    public CodeResponse executeCode(String code) {
        try {
            // Create temp directory
            File tempDir = Files.createTempDirectory("java-code").toFile();

            // Create Main.java file
            File javaFile = new File(tempDir, "Main.java");
            try (FileWriter writer = new FileWriter(javaFile)) {
                writer.write(code);
            }

            // Compile
            Process compileProcess = new ProcessBuilder("javac", javaFile.getAbsolutePath())
                    .directory(tempDir)
                    .start();

            compileProcess.waitFor();

            if (compileProcess.exitValue() != 0) {
                return new CodeResponse(readStream(compileProcess.getErrorStream()));
            }

            // Run
            Process runProcess = new ProcessBuilder("java", "Main")
                    .directory(tempDir)
                    .start();

            runProcess.waitFor();

            return new CodeResponse(readStream(runProcess.getInputStream()));

        } catch (Exception e) {
            return new CodeResponse("Error: " + e.getMessage());
        }
    }

    private String readStream(InputStream stream) throws IOException {
        return new String(stream.readAllBytes());
    }
}
