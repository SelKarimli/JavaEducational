public class Printf {
    public static void main(String[] args){
        String name = "Spongebob";
        char firstletter = 'S';
        int age=30;
        double height = 60.5;
        boolean isEmployed = true;
        System.out.printf("Hello %s\n",name);
        System.out.printf("Your name starts with a %c\n",firstletter);
        System.out.printf("You are %d years old\n",age);
        System.out.printf("You are %f cms tall\n",height);
        System.out.printf("Employed: %b\n", isEmployed);
        System.out.printf("%s is %d years old\n", name, age);
        double price1 = 900.99;
        double price2 = 10000.15;
        double price3 = -54000.01;
        System.out.printf("%f\n",price1);
        System.out.printf("%f\n",price2);
        System.out.printf("%f\n",price3);
        System.out.printf("%.2f\n",price1);
        //when we add plus after the percent sign it outputs
        //whether it is negative or positive
        System.out.printf("%+f\n",price1);
        System.out.printf("%+f\n",price2);
        System.out.printf("%+f\n",price3);
        //if you put , it'll seperate thousands and millions
        // like 9,342.34
        System.out.printf("%,f\n",price1);
        System.out.printf("%,f\n",price2);
        System.out.printf("%,f\n",price3);
        //( negative numbers are in ()
        System.out.printf("%(f\n",price1);
        System.out.printf("%(f\n",price2);
        System.out.printf("%(f\n",price3);
        // ' ' just shows whether a number a negative or not,
        // the positives will have a space before them
        System.out.printf("% f\n",price1);
        System.out.printf("% f\n",price2);
        System.out.printf("% f\n",price3);
        //padding
        System.out.printf("%04f\n",price1);
        System.out.printf("%04f\n",price2);
        System.out.printf("%04f\n",price3);
    }
}
