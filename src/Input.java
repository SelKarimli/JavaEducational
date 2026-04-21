import java.sql.SQLOutput;
import java.util.Scanner;
public class Input {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name");
        String name = scanner.nextLine();//takes full line: Bro Coder
        String leblebi = scanner.next();//takes only the first word: Bro
        System.out.println(name+leblebi);

        int age = scanner.nextInt();
        System.out.print("you are "+age+" years old");

        double gpa = scanner.nextDouble();
        System.err.println("Your gpa is "+gpa);

        System.out.println("are you a student? (true/false): ");
        boolean b=scanner.nextBoolean();
        if (b) System.out.println("youre a student");
        else System.out.println("youre not a student");
        scanner.close();
        //int double daxil edenden sonra string daxil edende
        // bezen problem ola bilir bunun ucun gerek
        // bir dene bos scanner.nextLine() lazimdir intden sonra
    }
}
