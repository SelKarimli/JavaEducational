import java.util.InputMismatchException;
import java.util.Scanner;
public class Exception {
    public void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        try{
            System.out.print("Enter a number:");
            int number=scanner.nextInt();
            System.out.println(number);
        }
        catch (ArithmeticException e){
            System.out.println("YOU CANT DIVIDE BY ZERO IDIOT");
        }
        catch (InputMismatchException e){
            System.out.println("THATS NOT A NUMBER DUMMY");
        }
        finally {

        }
        scanner.close();
    }
}
