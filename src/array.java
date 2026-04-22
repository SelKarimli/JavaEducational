import java.util.Arrays;
import java.util.Scanner;

public class array {
    public static void main(String[] args){
//        String[] fruits = {"apple","banana","orange","coconut"};
//        System.out.println(fruits);//we get a memory address
//        fruits[0]="pineapple";
//        Arrays.sort(fruits);
//        for (int i=0;i< fruits.length;i++) System.out.println(fruits[i]);
//        for (String fruit: fruits) System.out.println(fruit);
//        Arrays.fill(fruits, "pineapple");//hamisi pineapple olur
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        s.nextLine();
        String[] foods = new String[n];
        for(int i = 0;i< foods.length;i++)foods[i] = s.nextLine();
        for(String food : foods ) System.out.print(food+" ");
        s.close();
    }
}
