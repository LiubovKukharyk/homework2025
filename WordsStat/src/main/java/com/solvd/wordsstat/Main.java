package com.solvd.wordsstat;

import org.apache.commons.io.FileUtils;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) throws IOException {
        File inputFile = new File("text.txt");

        String content = FileUtils.readFileToString(inputFile, StandardCharsets.UTF_8);
        String[] wordsArray = content.replaceAll("[^\\p{L}\\p{Nd}]+", " ")
                                     .toLowerCase(Locale.ROOT)
                                     .trim()
                                     .split("\\s+");

        Set<String> resultSet = Arrays.stream(wordsArray)
                .collect(Collectors.groupingBy(words -> words, Collectors.summingInt(word -> 1)))
                .entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue(Comparator.reverseOrder()))
                .map(entry -> entry.getKey() + ": " + entry.getValue())
                .collect(Collectors.toCollection(LinkedHashSet::new));

        File resultFile = new File("result.txt");
        FileUtils.writeLines(resultFile, StandardCharsets.UTF_8.name(), resultSet);
    }
}

