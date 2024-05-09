import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class FileProcessor {
    private static final Set<String> STOP_WORDS = new HashSet<>();

    static {
        // Add stop words here
        STOP_WORDS.add("the");
        STOP_WORDS.add("and");
        STOP_WORDS.add("a");
        // ...
    }

    public static Map<String, Map<String, Integer>> processFiles(List<File> files) throws IOException {
        Map<String, Map<String, Integer>> fileWordsFrequency = new HashMap<>();

        for (File file : files) {
            Map<String, Integer> wordFrequencies = new HashMap<>();

            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] words = line.split("\\s+");

                    for (String word : words) {
                        word = word.replaceAll("[^a-zA-Z]", "").toLowerCase();

                        if (!STOP_WORDS.contains(word)) {
                            if (!wordFrequencies.containsKey(word)) {
                                wordFrequencies.put(word, 1);
                            } else {
                                wordFrequencies.put(word, wordFrequencies.get(word) + 1);
                            }
                        }
                    }
                }
            }

            fileWordsFrequency.put(file.getName(), wordFrequencies);
        }

        return fileWordsFrequency;
    }
}