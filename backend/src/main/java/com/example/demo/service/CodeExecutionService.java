package com.example.demo.service;

import org.springframework.stereotype.Service;
import javax.tools.*;
import java.io.*;
import java.nio.file.*;
import java.util.concurrent.TimeUnit;

@Service
public class CodeExecutionService {

    public String executeWithValidation(String code, String expectedOutput, String lang) {
        String filename = "Main_" + System.currentTimeMillis();

        try {
            switch (lang.toLowerCase()) {
                case "java":
                    return runJava(code, expectedOutput, filename);
                case "python":
                    return runPython(code, expectedOutput, filename);
                case "cpp":
                    return runCpp(code, expectedOutput, filename);
                default:
                    return "Error: Unsupported language.";
            }
        } catch (Exception e) {
            return "Execution Error: " + e.getMessage();
        }
    }

    private String runJava(String code, String expectedOutput, String filename) throws Exception {
        String className = filename;
        String updatedCode = code.replaceFirst("class\\s+Main", "class " + className);
        Path javaFile = Paths.get(className + ".java");
        Files.write(javaFile, updatedCode.getBytes());

        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler.run(null, null, null, javaFile.toString()) != 0) {
            Files.deleteIfExists(javaFile);
            return "Compilation Error: Check your Java syntax.";
        }

        return executeProcess(new ProcessBuilder("java", className), expectedOutput, javaFile, Paths.get(className + ".class"));
    }

    private String runPython(String code, String expectedOutput, String filename) throws Exception {
        Path pyFile = Paths.get(filename + ".py");
        Files.write(pyFile, code.getBytes());
        // Assumes 'python' or 'python3' is in your PATH
        return executeProcess(new ProcessBuilder("python", pyFile.toString()), expectedOutput, pyFile, null);
    }

    private String runCpp(String code, String expectedOutput, String filename) throws Exception {
        Path cppFile = Paths.get(filename + ".cpp");
        Files.write(cppFile, code.getBytes());
        // Assumes 'g++' is in your PATH
        Process compile = new ProcessBuilder("g++", cppFile.toString(), "-o", filename).start();
        if (!compile.waitFor(10, TimeUnit.SECONDS) || compile.exitValue() != 0) {
            Files.deleteIfExists(cppFile);
            return "Compilation Error: Check your C++ syntax.";
        }

        return executeProcess(new ProcessBuilder("./" + filename), expectedOutput, cppFile, Paths.get(filename));
    }

    private String executeProcess(ProcessBuilder pb, String expectedOutput, Path src, Path bin) throws Exception {
        long startTime = System.nanoTime();
        Process p = pb.start();
        boolean finished = p.waitFor(5, TimeUnit.SECONDS);

        if (!finished) {
            p.destroyForcibly();
            return "Error: Execution Timed Out.";
        }

        long durationMs = (System.nanoTime() - startTime) / 1_000_000;
        BufferedReader r = new BufferedReader(new InputStreamReader(p.getInputStream()));
        String actual = r.readLine(); // Basic single-line check
        actual = (actual == null) ? "" : actual.trim();

        Files.deleteIfExists(src);
        if (bin != null) Files.deleteIfExists(bin);

        boolean passed = actual.equals(expectedOutput.trim());
        return String.format("Status: %s\nRuntime: %d ms\nOutput: %s",
                passed ? "✅ PASSED" : "❌ FAILED", durationMs, actual);
    }
}