import java.util.Scanner;
public class isEmpty {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        if(name.isEmpty()) System.out.println("ENTER A NAME!");
        else System.out.println("Ok, "+name+" you're a submissive gg :)");
        scanner.close();
    }
}
