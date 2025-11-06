import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class data_and_time {
    public static void main(String[] args) {
    LocalDate dob=LocalDate.of(2006,8,16);
    LocalDate current=LocalDate.now();
        Period age=Period.between(dob,current);
        System.out.println("you age is :" );
        System.out.println("year : "+age.getYears()+" months : "+age.getMonths()+" days : "+age.getDays() );



    }
}
