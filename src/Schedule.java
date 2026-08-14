import java.util.*;
import java.time.*;
import java.time.temporal.*;
import java.time.format.DateTimeFormatter;

public class Schedule {
    // Declare empty localtime variables for later use
    private LocalTime minHour;
    private LocalTime maxHour;
    /* 
    SpecialInfo is useful in the case that no appointment time
    exists for a particular church or if there are unique procedures
    Note: This field is not always considered if there already is a time.
    */
    private String specialInfo = "";
    // Formatter string for am/pm text when printing time
    private String pattern = "hh:mm a";
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);

    // Overloaded constructor for specialInfo (unique schedules)
    public Schedule(String specialInfo) {
        this.specialInfo = specialInfo;
    }

    // Typical constructor for schedules with actual times
    public Schedule(int minHour, int minMinutes, int maxHour, int maxMinutes) {
        this.minHour = LocalTime.of(minHour, minMinutes);
        this.maxHour = LocalTime.of(maxHour, maxMinutes);
    }

    public LocalTime getMinHour() {
        return minHour;
    }

    public LocalTime getMaxHour() {
        return maxHour;
    }

    public String toString() {
        // Returns unique text if no schedule exists
        if (minHour == null && maxHour == null) {
            return specialInfo;
        }
        // Return formatted times
        else {
            return minHour.format(formatter) + " to " + maxHour.format(formatter);
        }
    }

    // Helper method for obtaining user inputs for time
    public static int getScheduleNumber(String text, int min, int max) {
        Scanner input = new Scanner(System.in);
        int num = min;
        boolean run = true;
        while (run) {
            try {
                System.out.println("Input your "+text+" ("+min+"-"+max+"):");
                num = input.nextInt();
                if (num >= min && num <= max) {
                    System.out.println("Set "+text+" to "+num);
                    run = false;
                }
                else {
                    System.out.println("Invalid number");
                    input.nextLine();
                }
            }
            catch (Exception e) {
                System.out.println("Invalid input");
                input.nextLine();
            }
        }
        return num;
    }

    // Algorithm for calculating overlaps between schedules
    public String getOverlap(Schedule churchSched) {
        Schedule mySched = this;
        long overlap;
        LocalTime minHour = mySched.getMinHour();
        LocalTime maxHour = mySched.getMaxHour();
        if (mySched.getMinHour().isBefore(churchSched.getMinHour())) {
            minHour = churchSched.getMinHour();
        }
        if (mySched.getMaxHour().isAfter(churchSched.getMaxHour())) {
            maxHour = churchSched.getMaxHour();
        }
        // Overlap is calculated in minutes
        overlap = minHour.until(maxHour, ChronoUnit.MINUTES);
        // Ignore negative overlap
        if (overlap < 0) {
            overlap = 0;
        }
        return ""+overlap+" ("+minHour.format(formatter)+"-"+maxHour.format(formatter)+")";
    }
}