import java.util.Scanner;
public class Enums {
    public void main(String[] args){
        Scanner s = new Scanner(System.in);
        String response = s.nextLine().toUpperCase();
        try{Day day = Day.valueOf(response);
        System.out.println(day);
        System.out.println(day.getDayNumber());
        switch (day){
            case MONDAY,TUESDAY,WEDNESDAY,THURSDAY,FRIDAY -> System.out.println("IT IS A WEEKDAY");
            case SATURDAY,SUNDAY -> System.out.println("It is a weekend");
        }}catch(IllegalArgumentException e){
            System.out.println("adam ol diqqili");
        }
        s.close();
    }
    public enum Day{
        SUNDAY(1), MONDAY(2), TUESDAY(3), WEDNESDAY(4),THURSDAY(5),FRIDAY(6),SATURDAY(7);
        private final int dayNumber;
        Day(int dayNumber){
            this.dayNumber=dayNumber;
        }
        public int getDayNumber(){
            return this.dayNumber;
        }
    }
}
