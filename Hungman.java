import java.util.Scanner;

public class Hungman {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ScretWord secretWord = new ScretWord();
        int attemptsLeft = 6;

        System.out.println("--- Welcome to Java Hangman! ---");

        while (attemptsLeft > 0 && !secretWord.isComplete()) {
            System.out.println("\nWord: " + secretWord.getVisualProgress());
            System.out.println("Attempts left: " + attemptsLeft);
            System.out.print("Guess a letter: ");
            
           String input = scanner.next();
            if (input.isEmpty()) continue;
            
            char guess = input.charAt(0);

            if (secretWord.tryLetter(guess)) {
                System.out.println("Nice! That letter is in the word.");
            } else {
                attemptsLeft--;
                System.out.println("Oops! That letter is not there.");
            }
        }


        if (secretWord.isComplete()) {
            System.out.println("\nCONGRATULATIONS! You won!");
            System.out.println("The word was: " + secretWord.getOriginalWord());
        } else {
            System.out.println("\nGAME OVER! You ran out of attempts.");
            System.out.println("The word was: " + secretWord.getOriginalWord());
        }
        
        scanner.close();
    }
}