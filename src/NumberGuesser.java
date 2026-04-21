import java.util.Random;
import java.util.Scanner;

public class NumberGuesser {
    public static void main(String[] args){
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        int guess;
        int attempts = 0;
        int randomNumber = random.nextInt(1,11);
        System.out.print("Number Guessing Game");
        do {
            System.out.print("Enter a guess:");
            guess = scanner.nextInt();
            attempts++;
            if(guess<randomNumber) System.out.println("TOO LOW! Try again");
            else if(guess>randomNumber) System.out.println("TOO HIGH! Try again");
            else System.out.println("You have won with "+attempts+" attempsts");
        }while(guess!=randomNumber);
    }
}
