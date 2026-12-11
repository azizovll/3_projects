import java.util.Scanner;

public class WheelOfFortune {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        String words[] = { "JAVA", "ARRAY", "METHOD", "STRING", "SCANNER", "LOOP", "BOOLEAN" };
        String word = words[(int) (Math.random() * words.length)];

        boolean revealed[] = new boolean[word.length()];
        String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String guessedLetters = "";
        int attempts = 6;
        int score = 0;

        System.out.println("===== WHEEL OF FORTUNE =====");
        System.out.println("Guess one letter A-Z or the whole word.");

        while (attempts > 0 && !isRevealed(revealed)) {
            System.out.println();
            printWord(word, revealed);
            System.out.println("Score: " + score + " | Attempts left: " + attempts);
            System.out.print("Guess: ");
            String guess = scanner.next().toUpperCase();

            if (guess.length() == 1) {
                char letter = guess.charAt(0);

                boolean validLetter = false;
                for (int i = 0; i < alphabet.length(); i++) {
                    if (alphabet.charAt(i) == letter) {
                        validLetter = true;
                    }
                }

                boolean alreadyGuessed = false;
                for (int i = 0; i < guessedLetters.length(); i++) {
                    if (guessedLetters.charAt(i) == letter) {
                        alreadyGuessed = true;
                    }
                }

                if (!validLetter) {
                    System.out.println("Invalid guess. Enter a letter A-Z.");
                } else if (alreadyGuessed) {
                    System.out.println("You already guessed " + letter + ".");
                } else {
                    guessedLetters += letter;
                    int found = 0;

                    for (int i = 0; i < word.length(); i++) {
                        if (word.charAt(i) == letter && !revealed[i]) {
                            revealed[i] = true;
                            found++;
                        }
                    }

                    if (found > 0) {
                        score += found * 10;
                        System.out.println("Correct! " + letter + " appears " + found + " time(s). +" + (found * 10));
                    } else {
                        attempts--;
                        System.out.println("Wrong letter.");
                    }
                }
            } else if (guess.length() == word.length()) {
                if (guess.equals(word)) {
                    int found = 0;
                    for (int i = 0; i < word.length(); i++) {
                        if (!revealed[i]) {
                            revealed[i] = true;
                            found++;
                        }
                    }
                    score += found * 10;
                    System.out.println("Correct word! +" + (found * 10));
                } else {
                    attempts--;
                    System.out.println("Wrong word.");
                }
            } else {
                System.out.println("Invalid guess. Enter one letter or a word with " + word.length() + " letters.");
            }
        }

        System.out.println("\n===== GAME OVER =====");
        if (isRevealed(revealed)) {
            System.out.println("You win!");
        } else {
            System.out.println("You lose!");
        }
        System.out.println("Word: " + word);
        System.out.println("Score: " + score);
    }

    public static void printWord(String word, boolean revealed[]) {
        System.out.print("Word: ");
        for (int i = 0; i < word.length(); i++) {
            if (revealed[i]) {
                System.out.print(word.charAt(i) + " ");
            } else {
                System.out.print("_ ");
            }
        }
        System.out.println();
    }

    public static boolean isRevealed(boolean revealed[]) {
        for (int i = 0; i < revealed.length; i++) {
            if (!revealed[i]) {
                return false;
            }
        }
        return true;
    }
}
