package com.example.task01;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.ProcessBuilder;
import java.nio.file.Path;

public class Task01Main {
    public static void main(String[] args) throws IOException, InterruptedException {
        //здесь вы можете вручную протестировать ваше решение, вызывая реализуемый метод и смотря результат
        // например вот так:


        System.out.println(extractSoundName(new File("task01/src/main/resources/3727.mp3")));

    }

    public static String extractSoundName(File file) throws IOException, InterruptedException {
        ProcessBuilder processBuilder = new ProcessBuilder();
        processBuilder.command("C:\\CustomFiles\\pjsMP3\\ffmpeg-master-latest-win64-gpl-shared\\bin\\ffprobe.exe", "-v", "error", "-of", "flat", "-show_format", file.getAbsolutePath())
                .redirectOutput(ProcessBuilder.Redirect.PIPE)
                .redirectError(ProcessBuilder.Redirect.INHERIT);
        Process process = processBuilder.start();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(process.getInputStream()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.contains("format.tags.title")) {
                    line = line.replace("\"", "");
                    line = line.replace("format.tags.title=", "");
                    int exitValue = process.waitFor();
                    if (exitValue != 0) {
                        System.err.println("Subprocess sdoh :(");
                        return "Subprocess sdoh :(";
                    }
                    return line;
                }
            }
        }
        return "format.tags.title was not found";
    }
}
