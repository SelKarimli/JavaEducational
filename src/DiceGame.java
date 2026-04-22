import java.util.Random;
import java.util.Scanner;

public class DiceGame {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int total=0;
        Random r = new Random();
        System.out.print("Enter the number of dice to roll");
        int numOfDice=s.nextInt();
        if(numOfDice>0){
            for(int i = 0; i<numOfDice; i++){
                int roll = r.nextInt(1,7);
                printDie(roll);
                total+=roll;
            }
            System.out.println("Your total is " + total);
        }else System.out.println("number of dice must be greater than 0");

        s.close();
    }
    static void printDie(int roll){
        String dice1 = """
                 -------
                |       |
                |   .   |
                |       |
                 -------
                """;
        String dice2 = """
                 -------
                | .     |
                |       |
                |      .|
                 -------
                """;
        String dice3 = """
                 -------
                |.      |
                |   .   |
                |      .|
                 -------
                """;
        String dice4 = """
                 -------
                |.     .|
                |       |
                |.     .|
                 -------
                """;
        String dice5 = """
                 -------
                |.     .|
                |   .   |
                |.     .|
                 -------
                """;
        String dice6 = """
                 -------
                |.     .|
                |.     .|
                |.     .|
                 -------
                """;
        switch (roll){
            case 1 -> System.out.print(dice1);
            case 2 -> System.out.print(dice2);
            case 3 -> System.out.print(dice3);
            case 4 -> System.out.print(dice4);
            case 5 -> System.out.print(dice5);
            case 6 -> System.out.print(dice6);
        }
    }
}
