import java.util.Random;
import java.util.Scanner;

public class SlotMachine {
    public static void main(String[] args){
        Scanner s = new Scanner ( System.in );
        int balance = 100;
        int bet;
        int payout;
        String[] row;
        System.out.println("Welcome to Java Slots");
        System.out.println("Symbols: 🩰 👢 👑 👒 🎩");
        while (balance > 0) {
            System.out.println("Current Balance: "+balance);
            System.out.print("Place your bet amount: ");
            bet=s.nextInt();
            if (bet>balance||bet<=0){
                System.out.println("Insufficient");
                continue;
            }
            else{
                balance-=bet;
                System.out.println(balance);
            }
            row = spinRow();
            payout = getPayout(row,bet);
            if(payout>0){
                System.out.println("You won "+payout);
                balance+=payout;
            }
            else System.out.println("you lost");
        }
    }
    static String[] spinRow(){
        String [] symbols = {"🩰", "👢", "👑", "👒", "🎩"};
        String[] row = new String[3];
        Random r = new Random();
        row[0] = symbols[r.nextInt(5)];
        row[1] = symbols[r.nextInt(5)];
        row[2] = symbols[r.nextInt(5)];
        System.out.println(row[0]+row[1]+row[2]);
        return row;
    }
    static int getPayout(String[] row, int bet){
        if(row[0].equals(row[1])&&row[1].equals(row[2]))
            return switch(row[0]){
            case "\uD83E\uDE70" -> bet*3;
            case "\uD83D\uDC62" -> bet*4;
            case "\uD83D\uDC51" -> bet*5;
            case "\uD83D\uDC52" -> bet*10;
            case "\uD83C\uDFA9" -> bet*20;
                default -> 0;
            };
        else if(row[0].equals(row[1])||row[1].equals(row[2]))
            return bet*2;
        else if(row[2].equals(row[0]))
            return bet*2;
        return 0;
    }
}
