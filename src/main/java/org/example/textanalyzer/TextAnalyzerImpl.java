package org.example.textanalyzer;

import jakarta.jws.WebService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.regex.*;

import java.util.*;

@WebService(
        endpointInterface = "org.example.textanalyzer.TextAnalyzer",
        serviceName = "TextAnalyzer"
)
public class TextAnalyzerImpl implements TextAnalyzer {
    private static final Logger logger = LoggerFactory.getLogger(TextAnalyzerImpl.class);

    @Override
    public int wordCounter(String text) {
        String patternString = "(?<=^|[\\s,.:?!])\\w+(?=$|[\\s,.:?!])";
        Pattern pattern = Pattern.compile(patternString);
        Matcher matcher = pattern.matcher(text);
        int count = 0;
        while (matcher.find()) {
            count++;
        }
        return count;
    }

    @Override
    public int charCounter(String text) {
        return text.length();
    }

    @Override
    public int phraseCounter(String text) {
        var phrases = text.split("[.?!]+");
        int count = 0;
        for (var phrase : phrases) {
            if (!phrase.trim().isEmpty())
                count++;
        }
        return count;
    }

    @Override
    public int wordOcurrences(String text, String word) {
        String patternString = "(?i)(?<=^|[\\s,.:?!])" + Pattern.quote(word) + "(?=$|[\\s,.:?!])";
        Pattern pattern = Pattern.compile(patternString);
        Matcher matcher = pattern.matcher(text);

        int count = 0;
        while (matcher.find()) {
            count++;
        }
        return count;
    }

    @Override
    public String mostUsedWord(String text) {
        String patternString = "(?<=^|[\\s,.:?!])\\w+(?=$|[\\s,.:?!])";
        Pattern pattern = Pattern.compile(patternString);
        Matcher matcher = pattern.matcher(text);
        Map<String, Integer> counts = new HashMap<>();
        while (matcher.find()) {
            String word = matcher.group().toLowerCase();
            counts.put(word, counts.getOrDefault(word, 0) + 1);
        }
        String mostUsedWord = "";
        int maxCount = 0;
        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            if (entry.getValue() > maxCount) {
                mostUsedWord = entry.getKey();
                maxCount = entry.getValue();
            }
        }
        return mostUsedWord;
    }

    @Override
    public String leastUsedWord(String text) {
        String patternString = "(?<=^|[\\s,.:?!])\\w+(?=$|[\\s,.:?!])";
        Pattern pattern = Pattern.compile(patternString);
        Matcher matcher = pattern.matcher(text);
        Map<String, Integer> counts = new HashMap<>();
        while (matcher.find()) {
            String word = matcher.group().toLowerCase();
            counts.put(word, counts.getOrDefault(word, 0) + 1);
        }
        String leastUsedWord = "";
        int minCount = text.length();
        for (Map.Entry<String, Integer> entry : counts.entrySet()) {
            if (entry.getValue() < minCount) {
                leastUsedWord = entry.getKey();
                minCount = entry.getValue();
            }
        }
        return leastUsedWord;
    }

    @Override
    public String replaceWord(String text, String wordBefore, String wordAfter) {
        String patternString = "(?i)(?<=^|[\\s,.:?!])" + Pattern.quote(wordBefore) + "(?=$|[\\s,.:?!])";
        return text.replaceAll(patternString, wordAfter);
    }
}
