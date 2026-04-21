import java.util.Scanner;
public class CompoundInterest {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        System.out.println("Enter the principal amount ");
        double principal=s.nextDouble();
        System.out.println("Enter the rate ");
        double rate=s.nextDouble()/100;
        System.out.println("Enter the times compounded per year");
        int timesCompounded=s.nextInt();
        System.out.println("Enter the amount of years ");
        int years=s.nextInt();
        System.out.println("Enter the amount ");
        double amount=principal*Math.pow(1+rate/timesCompounded, timesCompounded*years);
        System.out.printf("the amount after %d is %.0f",years,amount);
        s.close();
    }
}
