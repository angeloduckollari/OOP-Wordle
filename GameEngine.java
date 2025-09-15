import java.util.Scanner;

public class GameEngine {
    private static final int MAX_ATTEMPTS = 6;
    private final WordBank wordBank;
    private final Renderer renderer;
    private final Scanner scanner;

    public GameEngine() {
        this.wordBank = new WordBank();
        this.renderer = new Renderer();
        this.scanner = new Scanner(System.in);
    }

    public void play() {
        String secret = wordBank.getSecretWord();
        int attempts = 0;

        renderer.showWelcome();

        while (attempts < MAX_ATTEMPTS) {
            System.out.print("Enter guess (" + (MAX_ATTEMPTS - attempts) + " left): ");
            String guess = scanner.nextLine().trim().toLowerCase();

            if (!InputValidator.isValidGuess(guess, wordBank)) {
                System.out.println("Invalid guess. Try a valid 5-letter word from the list.");
                continue;
            }

            attempts++;
            Feedback feedback = new Feedback(secret, guess);
            renderer.showFeedback(guess, feedback);

            if (feedback.isCorrect()) {
                System.out.println("🎉 Congratulations! You guessed the word.");
                return;
            }
        }

        System.out.println("❌ Out of attempts! The word was: " + secret);
    }

    public static void main(String[] args) {
        new GameEngine().play();
    }
}
