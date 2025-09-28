package org.example;

import java.util.*;

public class DataManager {
    private List<String> history;      // Stores all results
    private Set<String> uniqueResults; // Stores unique results
    private Map<String, String> patternToResult; // Maps regex -> last result

    public DataManager() {
        history = new ArrayList<>();
        uniqueResults = new HashSet<>();
        patternToResult = new HashMap<>();
    }

    public void addResult(String pattern, String result) {
        history.add(result);
        uniqueResults.add(result);
        patternToResult.put(pattern, result);
    }

    public List<String> getHistory() {
        return history;
    }

    public Set<String> getUniqueResults() {
        return uniqueResults;
    }

    public Map<String, String> getPatternToResult() {
        return patternToResult;
    }
}
