import java.util.Scanner;

public class BankingProgram {

    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args){
        double balance = scanner.nextDouble();
        boolean isRunning = true;
        int choice;
        System.out.println("*****\nBanking Program\n*****\n1.Show Balance\n2.Deposit\n3.Withdraw\n4.Exit");
        while(isRunning){
        System.out.println("Enter you choice 1-4");
        choice = scanner.nextInt();
        switch (choice){
            case 1 -> showBalance(balance);
            case 2 -> balance+=deposit();
            case 3 -> balance-=withdraw(balance);
            case 4 -> isRunning =false;
            default-> System.out.println("Invalid choice");
        }}
        System.out.println("Have a nice day!");
        scanner.close();
    }
    static void showBalance(double balance){
        System.out.printf("$%.2f",balance);
    }
    static double deposit(){
        System.out.println("Enter an amount to be deposited:");
        double amount=scanner.nextDouble();
        if (amount<0){
            System.out.println("Amount can't be negative");
            return 0;
        }
        else return amount;
    }
    static double withdraw(double balance){
        System.out.println("enter amount to be withdrawn");
        double amount = scanner.nextDouble();
        if(amount>balance){
            System.out.println("insufficient funds");
            return 0;
        }else if(amount<0){
            System.out.println("amount cant be negative");
            return 0;
        }else return amount;
    }
}
