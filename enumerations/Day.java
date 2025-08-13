package enumerations;

import java.util.EnumSet;


public enum Day {
    monday,thuesday,wednesday,thuresday,friday,satuerday,sunday;
}
//class EnumMain{
//    public static void main(String[] args) {
//        Day d = Day.valueOf("friday");
//        System.out.println("d");
//
//        for (Day day : Day.values()) {
//            System.out.println(day);
//        }
//
//        }
//    }
//
//class Main{
//    public static void main(String[] args) {
//        EnumSet<Day> weekend = EnumSet.of (Day.sunday,Day.monday);
//
//        for (Day day: weekend){
//            System.out.println(day);
//        }
//    }
//}

class Main {
    public static void main(String[] args) {
        EnumSet<Day> weekdays = EnumSet.range(Day.monday,Day.friday);
        boolean isSaturdayWeekday = weekdays.contains(Day.friday);
        System.out.println("is saturday a weekdays? " + isSaturdayWeekday);
    }
}



