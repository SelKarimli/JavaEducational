import java.util.TimerTask;
import java.util.Timer;
public class TimerTimerTask {
    public void main(String[] args){
        Timer timer = new Timer();
        TimerTask task = new TimerTask() {
            int count =10;
            @Override
            public void run() {
                System.out.println(count);
                count --;
                if(count<=0){
                    System.out.println("Task Complete");
                    timer.cancel();
                }
            }
        };
        timer.schedule(task,0,1000);
    }
}
