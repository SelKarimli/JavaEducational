import java.util.ArrayList;
import java.util.Collection;
import java.util.Scanner;

public class ArrayLists {
    public void main(String[] args){
        Scanner scanner =new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<Integer>();
        list.add(3);
        list.add(2);
        list.add(1);
        list.add(scanner.nextInt());
        System.out.println(list);
        list.remove(0);
        list.set(1,100);
        System.out.println(list);
        System.out.println(list.get(1));
        System.out.println(list.size());
        //Collection.sort(list);
        scanner.close();
    }
}
