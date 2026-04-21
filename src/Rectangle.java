import java.util.Scanner;
public class Rectangle {
    public static void main(String[] args){
        double width = 0;
        double height = 0;
        double area = 0;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a width: ");
        width = scanner.nextDouble();
        System.out.println("Enter a height: ");
        height = scanner.nextDouble();
        scanner.close();
        area = width * height;
        System.out.println("The area of your rectangle is "+area+"cm²");//numlockda alt+0178
    }
}
