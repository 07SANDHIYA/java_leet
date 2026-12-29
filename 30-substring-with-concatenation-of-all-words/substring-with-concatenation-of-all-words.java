
import java.util.*;

class Solution {
    public List<Integer> findSubstring(String s, String[] words) {

        List<Integer> result = new ArrayList<>();

        int wordLength = words[0].length();
        int totalWords = words.length;
        int totalLength = wordLength * totalWords;

        // Store how many times each word should appear
        Map<String, Integer> wordCount = new HashMap<>();

        for (String word : words) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }

        // Check every possible starting position
        for (int i = 0; i < wordLength; i++) {

            int left = i;
            int count = 0;

            Map<String, Integer> seenWords = new HashMap<>();

            for (int right = i; right + wordLength <= s.length(); right += wordLength) {

                // Extract one word from the string
                String currentWord = s.substring(right, right + wordLength);

                // If the word is not in the given array
                if (!wordCount.containsKey(currentWord)) {
                    seenWords.clear();
                    count = 0;
                    left = right + wordLength;
                    continue;
                }

                // Count the current word
                seenWords.put(currentWord,
                        seenWords.getOrDefault(currentWord, 0) + 1);

                count++;

                // Remove extra occurrences of a word
                while (seenWords.get(currentWord) > wordCount.get(currentWord)) {

                    String leftWord = s.substring(left, left + wordLength);

                    seenWords.put(leftWord, seenWords.get(leftWord) - 1);

                    count--;
                    left += wordLength;
                }

                // All required words are found
                if (count == totalWords) {
                    result.add(left);

                    // Move the window forward
                    String leftWord = s.substring(left, left + wordLength);

                    seenWords.put(leftWord, seenWords.get(leftWord) - 1);

                    count--;
                    left += wordLength;
                }
            }
        }

        return result;
    }
}
