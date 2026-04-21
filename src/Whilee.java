import java.util.Scanner;
public class Whilee {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        String name = "";
        while(name.isEmpty())name=s.nextLine();
        System.out.println("Hello "+name);
        s.close();
    }
}
