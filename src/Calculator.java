import java.util.Scanner;
public class Calculator {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Eded daxil et:");
        int eded1 = scanner.nextInt();
        System.out.print("Eded daxil et:");
        int eded2 = scanner.nextInt();
        System.out.print("Operator daxil et:");
        char c = scanner.next().charAt(0);
        switch (c){
            //case '/' -> eded2==0 ? System.out.println("0 ola bilmez"):System.out.println(eded1/eded2);
            case '*' ->System.out.println(eded1*eded2);
            case '-' ->System.out.println(eded1-eded2);
            case '+' ->System.out.println(eded1+eded2);
            case '%' ->System.out.println(eded1%eded2);
            case '^' ->System.out.println(Math.pow(eded1,eded2));
            case '/' ->{
                if(eded2==0) System.out.println("olmaz 0a bolmek");
                else System.out.println(eded1/eded2);
            }
            default -> System.out.println("invalid operator");
        }
        scanner.close();
    }
}
