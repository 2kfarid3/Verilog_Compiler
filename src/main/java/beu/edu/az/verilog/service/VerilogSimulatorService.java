package beu.edu.az.verilog.service;

import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;

@Service
public class VerilogSimulatorService {

    public String simulateVerilogCode(String code) throws IOException, InterruptedException {

        Path tempFile = Files.createTempFile("verilog_", ".v");
        Files.writeString(tempFile, code);

        String outputPath = tempFile.toAbsolutePath().toString().replace(".v", ".out");

        Process compile = new ProcessBuilder("iverilog", "-o", outputPath, tempFile.toString())
                .redirectErrorStream(true)
                .start();
        compile.waitFor();

        Process simulate = new ProcessBuilder("vvp", outputPath)
                .redirectErrorStream(true)
                .start();

        BufferedReader reader = new BufferedReader(new InputStreamReader(simulate.getInputStream()));
        StringBuilder output = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            output.append(line).append("\n");
        }

        simulate.waitFor();


//        Files.deleteIfExists(tempFile);
//        Files.deleteIfExists(Path.of(outputPath));

        return output.toString();
    }
}
