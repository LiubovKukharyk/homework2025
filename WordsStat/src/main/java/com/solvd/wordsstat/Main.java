package com.solvd.wordsstat;

import org.apache.commons.io.FileUtils;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.logging.*;
import java.util.logging.Formatter;
import java.util.stream.Collectors;

public class Main {
    private static final Logger RESULTS = Logger.getLogger("resultLogger");
    private static final Logger ERRORS = Logger.getLogger("errorLogger");
    private static FileHandler resultFileHandler;
    private static FileHandler systemLogFileHandler;

    public static void main(String[] args) throws IOException {
        RESULTS.setUseParentHandlers(false);
        ERRORS.setUseParentHandlers(false);
        RESULTS.setLevel(Level.INFO);
        ERRORS.setLevel(Level.INFO);

        resultFileHandler = new FileHandler("result.txt", false);
        resultFileHandler.setLevel(Level.INFO);
        resultFileHandler.setFormatter(new Formatter() {
            @Override
            public String format(LogRecord record) {
                return record.getMessage() + System.lineSeparator();
            }
        });
        RESULTS.addHandler(resultFileHandler);

        systemLogFileHandler = new FileHandler("WordsStat.log", false);
        systemLogFileHandler.setLevel(Level.INFO);
        systemLogFileHandler.setFormatter(new SimpleFormatter());
        ERRORS.addHandler(systemLogFileHandler);

        File inputFile = new File("text.txt");
        if (!inputFile.exists()) {
            ERRORS.severe("File not found: " + inputFile.getAbsolutePath());
            return;
        }

        String content = FileUtils.readFileToString(inputFile, "UTF-8");
        String[] wordsArray = content.replaceAll("[^\\p{L}\\p{Nd}]+", " ")
                .toLowerCase(Locale.ROOT).trim().split("\\s+");

        Map<String, Integer> wordCountMap = Arrays.stream(wordsArray)
            .collect(Collectors.toMap(
                word -> word,
                word -> 1,
                Integer::sum
            ));

        LinkedHashSet<String> resultSet = wordCountMap.entrySet().stream()
            .sorted(Map.Entry.<String, Integer>comparingByValue(Comparator.reverseOrder()))
            .map(entry -> entry.getKey() + ": " + entry.getValue())
            .collect(Collectors.toCollection(LinkedHashSet::new));

        resultSet.forEach(RESULTS::info);

        resultFileHandler.close();
        systemLogFileHandler.close();

        try {
            File resultFile = new File("result.txt");
            if (resultFile.exists() && Desktop.isDesktopSupported()) {
                Desktop.getDesktop().open(resultFile);
            } else {
                ERRORS.warning("No result file is found");
            }
        } catch (IOException e) {
            ERRORS.severe("Error opening result file: " + e.getMessage());
        }
    }
}
