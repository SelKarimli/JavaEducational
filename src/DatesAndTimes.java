import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class DatesAndTimes {
    public void main(String[] args){
        LocalDate date =LocalDate.now();
        LocalTime time = LocalTime.now();
        LocalDateTime dateTime = LocalDateTime.now();
        Instant instant = Instant.now();
        //Custom format
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String newDateTime = dateTime.format(formatter);
        System.out.println(newDateTime);
        LocalDateTime date1 = LocalDate.of(2024,12,25).atStartOfDay();
        LocalDateTime date2 = LocalDateTime.of(2025,12,25,0,0,0);
        System.out.println(date2);
        if(date1.isBefore(date2)) System.out.println(date1 +" is earlier than "+date2);
        else if(date1.isAfter(date2))System.out.println(date1 +" is later than "+date2);
        else System.out.println(date1 +" is equal to "+date2);
    }
}
