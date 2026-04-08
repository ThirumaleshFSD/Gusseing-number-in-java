import java.util.*;

public class Guessing {

    public static void guessingNumberGame() {

        Scanner sc = new Scanner(System.in);

        int number = 1 + (int)(100 * Math.random());
        int K = 5;

        System.out.println("Number between 1 and 100 is chosen.");
        System.out.println("You have " + K + " attempts.");

        for (int i = 0; i < K; i++) {

            System.out.print("Enter your guess: ");
            int guess = sc.nextInt();

            if (guess == number) {
                System.out.println("Correct! You guessed it.");
                sc.close();
                return;
            }

            else if (guess < number) {
                System.out.println("Number is greater than " + guess);
            }

            else {
                System.out.println("Number is less than " + guess);
            }

        }

        System.out.println("You lost. Correct number was: " + number);

        sc.close();
    }

    public static void main(String[] args) {

        guessingNumberGame();

    }
}