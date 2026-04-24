import java.util.Scanner;

public class Threading {
    public void main(String[] args)
    {
        Scanner s = new Scanner(System.in);
        My my = new My();
        Thread thread= new Thread(my);
        thread.setDaemon(true);
        thread.start();

        System.out.println("You have 5 seconds to enter your name");
        System.out.print("Enter your name: ");
        String name = s.nextLine();
        System.out.println("Hello "+ name);
        s.close();
    }
    public class My implements Runnable{
        @Override
        public void run(){
            for(int i=1;i<=5;i++){
                try{Thread.sleep(1000);}
                catch(InterruptedException e){
                    System.out.println("thread was interruptes");}
                if(i==5){
                    System.out.println("TIMEOUT");
                    System.exit(0);
                }
            }
        }
    }
}
