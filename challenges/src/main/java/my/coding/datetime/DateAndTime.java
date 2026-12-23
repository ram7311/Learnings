package my.coding.datetime;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.Set;

/*
before java 8 legacy classes are Data and Calendar
mutable, confusion, limited(zones)
Date will be available on two packages java.util, java.sql
if create a data object it will give time too weired
to format the date we need to import java.text
Not thread safe : Unlike old java.util.Date which is not thread safe the new date-time API is immutable and doesn’t have setter methods.
Less operations : In old API there are only few date operations but the new API provides us with many date operations.
*/
public class DateAndTime {

    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        System.out.println(today);
        int dayOfMonth = today.getDayOfMonth();
        DayOfWeek dayOfWeek = today.getDayOfWeek();
        int dayOfYear = today.getDayOfYear();

        System.out.println(dayOfWeek+" -- "+dayOfMonth+" -- "+dayOfYear);
        LocalDate later = today.plusDays(6);
        System.out.println(later);

        LocalDate bday = LocalDate.of(2000,07,27);
        System.out.println(bday);

        //Time

        LocalTime now = LocalTime.now();
        System.out.println(now);
        LocalTime localTime = LocalTime.of(10, 41);
        System.out.println(localTime);

        LocalDate parse = LocalDate.parse("2000-12-20");
        System.out.println(parse);
        LocalDateTime localDateTime = LocalDateTime.now();
        System.out.println(localDateTime);

        //Zone

        ZonedDateTime zone = ZonedDateTime.now();
        System.out.println(zone);

        Set<String> availableZoneIds = ZoneId.getAvailableZoneIds();

        //availableZoneIds.forEach(System.out::println);

        ZonedDateTime zonedDateTime = ZonedDateTime.of(2000,12,10,3,15,50,555, ZoneId.of("Africa/Luanda"));
        System.out.println(zonedDateTime);

        //Duration class is to calculate the difference between two time points, we use this to check in seconds if more than that go for period

        Instant start =Instant.now();
        System.out.println(start);

        //providing some delay
        int i =0;
        while(i<10000000){
            i++;
        }

        Instant end = Instant.now();
        Duration duration = Duration.between(end,start);
        System.out.println(duration);

       int diff =  end.compareTo(start);
        System.out.println(diff);


        //Period . is to check the difference between more than seconds

        LocalDate l1 = LocalDate.now();
        LocalDate l2 = LocalDate.of(2000,7, 25);
        Period diffPeriod = Period.between(l1,l2);
        System.out.println(diffPeriod);

        //format date

        DateTimeFormatter myformat = DateTimeFormatter.ofPattern("dd/MM/yy");
        LocalDate currentDay = LocalDate.now();
        String current = currentDay.format(myformat);
        System.out.println(current);
    }

}
