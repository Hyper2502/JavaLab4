
import java.time.LocalDate;
import java.util.Scanner;

public class DaysUntilNextMonth {

    DaysUntilNextMonth(int day, int month, int year){
        LocalDate currentDate = LocalDate.of(year, month, day);
        int daysInCurrentMonth =  currentDate.lengthOfMonth();

        int result = daysInCurrentMonth - day;

        System.out.println(result);

    }

    public static void main(String[] args){
        try(Scanner sc = new Scanner(System.in)){
            System.out.println("Please Enter Your Date as the following yyyy/mm/dd: ");
            int year = sc.nextInt();
            int month = sc.nextInt();
            int day = sc.nextInt();
            DaysUntilNextMonth theResult = new DaysUntilNextMonth(day,month, year);

        }
    }
}
