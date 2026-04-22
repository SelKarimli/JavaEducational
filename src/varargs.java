public class varargs {
    public static void main(String[] args){
        System.out.println(add(1,2,3,4));
        System.out.println(average(1,2,3,4,5));
    }
    static int add(int... numbers){
        int sum =0;
        for (int number:numbers)sum+=number;
        return sum;
    }
    static int average(int... numbers){
        int sum=0;
        int say= numbers.length;
        for(int number:numbers)sum+=number;
        return sum/say;
    }
}
