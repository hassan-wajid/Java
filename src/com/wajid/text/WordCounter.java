package com.wajid.text;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Case-insensitive whole-token word counter and frequency analyzer.
 */
public final class WordCounter {

    private static final Pattern TOKEN_PATTERN = Pattern.compile("[\\p{L}\\p{N}_]+(?:[+#.][\\p{L}\\p{N}_+]*|[+]{2})?");

    private WordCounter() {
    }

    public static int countOccurrences(String text, String targetWord) {
        Objects.requireNonNull(text, "Text must not be null");
        Objects.requireNonNull(targetWord, "Target word must not be null");

        String trimmed = targetWord.trim();
        if (trimmed.isEmpty() || text.isEmpty()) {
            return 0;
        }

        char first = trimmed.charAt(0);
        char last = trimmed.charAt(trimmed.length() - 1);
        String leftGuard = isWordChar(first)
                ? "(?<![A-Za-z0-9_])"
                : "(?:^|(?<=[\\s(\\[{\"'.,:;!?/\\\\-]))";
        String rightGuard = isWordChar(last)
                ? "(?![A-Za-z0-9_])"
                : "(?:$|(?=[\\s)\\]}\"'.,:;!?/\\\\-]))";

        Pattern pattern = Pattern.compile(
                leftGuard + Pattern.quote(trimmed) + rightGuard,
                Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE
        );
        Matcher matcher = pattern.matcher(text);
        int count = 0;
        while (matcher.find()) {
            count++;
        }
        return count;
    }

    public static Map<String, Integer> wordFrequencies(String text) {
        Objects.requireNonNull(text, "Text must not be null");
        Map<String, Integer> counts = new LinkedHashMap<>();
        Matcher matcher = TOKEN_PATTERN.matcher(text.toLowerCase(Locale.ROOT));
        while (matcher.find()) {
            String token = matcher.group();
            counts.put(token, counts.getOrDefault(token, 0) + 1);
        }
        return counts;
    }

    public static int countInFile(Path filePath, String targetWord) throws IOException {
        Objects.requireNonNull(filePath, "File path must not be null");
        String content = Files.readString(filePath, StandardCharsets.UTF_8);
        return countOccurrences(content, targetWord);
    }

    private static boolean isWordChar(char ch) {
        return Character.isLetterOrDigit(ch) || ch == '_';
    }

    public static void main(String[] args) throws IOException {
        String text = null;
        Path file = null;
        String word = null;

        for (int i = 0; i < args.length; i++) {
            if ("--text".equals(args[i]) && i + 1 < args.length) {
                text = args[++i];
            } else if ("--file".equals(args[i]) && i + 1 < args.length) {
                file = Path.of(args[++i]);
            } else if ("--word".equals(args[i]) && i + 1 < args.length) {
                word = args[++i];
            }
        }

        if (word == null || (text == null && file == null)) {
            System.out.println("Usage: WordCounter (--text <text> | --file <path>) --word <token>");
            return;
        }

        int count = (file != null) ? countInFile(file, word) : countOccurrences(text, word);
        System.out.println("Occurrences of '" + word + "': " + count);
    }
}
