package org.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        RegexProcessor regexProcessor = new RegexProcessor();
        DataManager dataManager = new DataManager();

        String text = "My phone is 0789001122 and my email is test@gmail.com";
        String regex = "\\d+";

        // Find matches
        List<String> matches = regexProcessor.findMatches(text, regex);
        System.out.println("Matches: " + matches);

        // Replace
        String replaced = regexProcessor.replaceMatches(text, regex, "[NUMBER]");
        System.out.println("Replaced: " + replaced);

        // Save result
        dataManager.addResult(regex, replaced);
        System.out.println("History: " + dataManager.getHistory());
        System.out.println("Unique Results: " + dataManager.getUniqueResults());
        System.out.println("Pattern->Result Map: " + dataManager.getPatternToResult());
    }
}
