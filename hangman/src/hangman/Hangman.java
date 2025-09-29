package hangman;
import java.util.Scanner;

public class Hangman {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        //interchangeable word
        String word = "java";
        word = word.toLowerCase();

        //tracks guessed letters
        char[] guessed = new char[word.length()];
        for (int i = 0; i < guessed.length; i++) {
            guessed[i] = '_';
        }

        int lives = 6; // number of wrong guesses allowed
        boolean wordGuessed = false;

        System.out.println("~~~ Hang Man ~~~");
        System.out.println("Guess the word");

        //game loop
        while (lives > 0 && !wordGuessed) {
            //shows current progress
            System.out.print("Word: ");
            for (char c : guessed) {
                System.out.print(c + " ");
            }
            System.out.println("\nLives left: " + lives);

            //players guess
            System.out.print("Enter a letter: ");
            char guess = input.next().toLowerCase().charAt(0);

            boolean correctGuess = false;
            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == guess && guessed[i] == '_') {
                    guessed[i] = guess;
                    correctGuess = true;
                }
            }

            if (!correctGuess) {
                lives--;
                System.out.println("Wrong guess!");
            } else {
                System.out.println("Good guess!");
            }

            //checks to see if word fully guessed
            wordGuessed = true;
            for (char c : guessed) {
                if (c == '_') {
                    wordGuessed = false;
                    break;
                }
            }
            System.out.println();
        }

        //ends game
        if (wordGuessed) {
            System.out.println("Congratulations! You guessed the word: " + word);
        } else {
            System.out.println("Game Over! The word was: " + word);
        }

        input.close();
    }
}