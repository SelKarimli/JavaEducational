import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {
public static void main(String[] args){
    Scanner s =new Scanner(System.in);
    Random random = new Random();
    String[] choices = {"rock","paper","scissors"};
    String playerChoice;
    String computerChoice;
    String playAgain="yes";
    System.out.print("enter your move(Rock,Paper,Scissors)");
    playerChoice =s.nextLine().toLowerCase();
    if(!playerChoice.equals("rock")&&!playerChoice.equals("paper")&&!playerChoice.equals("scissors")){
        System.out.println("invalid choice");
    }
    computerChoice = choices[random.nextInt(3)];
    System.out.println("Computer check:"+computerChoice);
    if (playerChoice.equals(computerChoice)) System.out.println("ITs a tie");
    else if ((playerChoice.equals("rock")&&computerChoice.equals("scissors"))||
            (playerChoice.equals("scissors")&&computerChoice.equals("paper"))||
            (playerChoice.equals("paper")&&computerChoice.equals("rock")))
            System.out.println("you win");
    else System.out.println("you lose, loser!");
    s.close();
}
}
