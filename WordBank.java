import java.util.*;

public class WordBank {
    private final List<String> words = Arrays.asList(
        "apple", "train", "grape", "stone", "light",
        "crane", "house", "water", "bread", "plane"
    );
    private final Random random = new Random();

    // Pick a random secret word
    public String getSecretWord() {
        return words.get(random.nextInt(words.size()));
    }

    // Simple validity check
    public boolean isWordValid(String word) {
        return words.contains(word.toLowerCase());
    }
}
