import java.util.Scanner;
public class MadLibs {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        String adj1=s.nextLine();
        String noun1=s.nextLine();
        String adj2=s.nextLine();
        String verb1=s.nextLine();
        String adj3=s.nextLine();
        System.out.println("Today i went to a "+adj1+" zoo");
        System.out.println("In an exhibit, i saw a " +noun1+".");
        System.out.println(noun1 + " was " + adj2+" and "+verb1+"!");
        System.out.println("I was " +adj3+"!");
        s.close();
    }
}
