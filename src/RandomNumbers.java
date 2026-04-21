import java.util.Random;
public class RandomNumbers {
    public static void main(String[] args){
        Random random = new Random();
        int number;
        number=random.nextInt(1,6);//6 not included
        //nextDouble,nextBoolean
        System.out.println(number);
    }
}
