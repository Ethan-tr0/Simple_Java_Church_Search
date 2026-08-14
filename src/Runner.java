import java.util.*;

public class Runner
{
    public static void main(String[] args)
    {
        User user = new User();

        // ArrayList of churches
        ArrayList<Church> churches = new ArrayList<Church>(
                List.of(
                        new ProtestantChurch(
                                "First Lutheran Church",
                                new Schedule(10, 0, 11, 0)
                        ),
                        new ProtestantChurch(
                                "Crossroads Church",
                                new Schedule(9, 30, 10, 30)
                        ),
                        new OrthodoxChurch(
                                "Saint Gregorios Church",
                                new Schedule(9, 45, 10, 45),
                                new Schedule("appointment only")
                        ),
                        new OrthodoxChurch(
                                "Assumption of the Holy Virgin Church",
                                new Schedule(9, 0, 10, 30),
                                new Schedule(17, 45, 18, 45)
                        ),
                        new CatholicChurch(
                                "Saint Paul's Roman Catholic Church",
                                new Schedule(11, 0, 12, 0),
                                new Schedule(16, 15, 17, 0)
                        ),
                        new CatholicChurch(
                                "Saint Andrew's Roman Catholic Church",
                                new Schedule(10, 30, 11, 30),
                                new Schedule(16, 0, 16, 45)
                        )
                )
        );

        // User preferences
        // Name input
        Scanner input = new Scanner(System.in);
        Display.printSection("SETTINGS");
        user.setUserPreferences();
        // Remove unpreferred churches based on user preference
        if (user.getIsApostolic()) {
            for (int i = churches.size()-1; i>=0; i--) {
                if (churches.get(i) instanceof ProtestantChurch) {
                    System.out.println("Removed "+churches.get(i).getName());
                    churches.remove(i);
                }
            }
        }

        // Main menu inputs
        int choice = 1;
        do {
            Display.printSection("MAIN MENU");
            System.out.println("Welcome, " + user.getName() + ".");
            System.out.println("Input a number (1-3)");
            System.out.println("1: view information on churches");
            System.out.println("2: church finder");
            System.out.println("3: quit");
            boolean running = true;
            // Main menu process
            while (running) {
                try {
                    choice = input.nextInt();
                    running = false;
                    switch (choice) {
                        // View information on churches
                        case 1:
                            Display.printSection("LIST OF CHURCHES:");
                            for (int i = 0; i<churches.size(); i++) {
                                System.out.println("#"+(i+1)+": "+churches.get(i).getName());
                            }
                            boolean validChurch = false;
                            int churchChoice = 1;
                            while (!validChurch) {
                                try {
                                    System.out.println("Which number church would you like to view: ");
                                    churchChoice = input.nextInt();
                                    for (int i = 0; i<churches.size(); i++)
                                    {
                                        if (i == churchChoice-1) {
                                            validChurch = true;
                                            Church curChurch = churches.get(i);
                                            Display.printSection("Information on "+curChurch.getName());
                                            if (curChurch instanceof ApostolicChurch) {
                                                System.out.println(((ApostolicChurch)curChurch).getConfessionSchedule());
                                            }
                                            System.out.println(curChurch.getAssemblySchedule());

                                        }
                                    }
                                    // Warn the user if they input a number that doesn't work
                                    if (!validChurch) {
                                        System.out.println("The number you wrote isn't valid");
                                        input.nextLine();
                                    }
                                }
                                catch (Exception e)
                                {
                                    System.out.println("Invalid input");
                                    input.nextLine();
                                }
                            }
                            break;
                        //  Schedule/church comparison algorithm
                        case 2:
                            Display.printSection("CHURCH FINDER:");
                            System.out.println("Input your schedule. The program will find your most compatible churches based on its assembly schedule");
                            System.out.println("Input your times of availability:");
                            // Create a new schedule object based on valid user inputs
                            int minHour = Schedule.getScheduleNumber("min hour", 0, 23);
                            int minMin = Schedule.getScheduleNumber("min minutes", 0, 59);
                            int maxHour = Schedule.getScheduleNumber("max hour", 0, 23);
                            int maxMin = Schedule.getScheduleNumber("max minutes", 0, 59);
                            Schedule userSched = new Schedule(minHour, minMin, maxHour, maxMin);
                            int favIndex = 0;
                            String hrsText = "";
                            boolean foundCompatible = false;
                            long lastDuration = Integer.MIN_VALUE;
                            // Iterate through all churches to find the most compatible one
                            for (int i = 0; i<churches.size(); i++) {
                                Schedule churchSched = churches.get(i).getAssemblyObj();
                                String overlapResult = userSched.getOverlap(churchSched);
                                long duration = Long.parseLong(overlapResult.substring(0, overlapResult.indexOf(" ")));
                                if (duration > lastDuration && duration > 0) {
                                    foundCompatible = true;
                                    lastDuration = duration;
                                    hrsText = overlapResult.substring(overlapResult.indexOf(" ")+1);
                                    favIndex = i;
                                }
                            }
                            // Print result and if none exist, then display a special message
                            if (foundCompatible) {
                                Display.printSection("Your most compatible church:");
                                Church favChurch = churches.get(favIndex);
                                System.out.println(favChurch.getName());
                                System.out.println("Your schedule shares "+lastDuration+" minutes "+hrsText+" with this church's " +favChurch.getAssemblySchedule());
                            }
                            else {
                                Display.printSection("INCOMPATIBLE SCHEDULE");
                                System.out.println("No compatible church found with your schedule.");
                            }
                            break;
                        case 3:
                            break;
                        // Invalid numbers go to this case
                        default:
                            System.out.println("The given number isn't an option.");
                            break;
                    }
                }
                // Invalid input data types go to this exception
                catch (Exception e)
                {
                    System.out.println("Try again");
                    // Clear scanner buffer
                    input.nextLine();
                }
            }
        } while (choice != 3);
        // Quit when user inputs 3
        System.out.println("Exiting program.");
    }
}