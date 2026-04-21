import java.util.Scanner;
public class AreaOfCircle {
    public static void main (String[] args){
        Scanner s = new Scanner(System.in);
        double r = s.nextDouble();
        s.close();
        double c = 2*Math.PI*r;
        System.out.printf("The circumference is %.1f cm\n",c);
        c*=r/2;
        System.out.printf("The area is %.1f cm²\n",c);
        c=c *4/3*r;
        System.out.printf("The volume %.1f cm³\n",c);
    }
}
