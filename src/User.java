import java.util.*;

public class User {
    // User data
    private String name;
    private boolean isApostolic = true;

    // Empty constructor because variables are set in the Runner class
    public User() {};

    public void setName(String name) {
        System.out.println("Set name to " + name);
        this.name = name;
    }

    // Displays message based on user choice and also initializes variable
    public void setIsApostolic(boolean isApostolic) {
        if (isApostolic) {
            System.out.println("Only apostolic churches will be displayed.");
        }
        else {
            System.out.println("Protestant churches will be considered.");
        };
        this.isApostolic = isApostolic;
    }

    public String getName() {
        return name;
    }

    public boolean getIsApostolic() {
        return isApostolic;
    }

    // Process for user preference setup
    public void setUserPreferences() {
        Scanner input = new Scanner(System.in);
        String nameChoice;
        do {
            System.out.print("What is your name: ");
            nameChoice = input.nextLine();
            // Warning
            if (nameChoice.length() < 1) {
                System.out.println("The name you wrote is too short.");
            }
        } while (nameChoice.length() < 1);
        setName(nameChoice);
        // Apostolic preference
        String aposChoice = "";
        do {
            System.out.print("Do you only want to see apostolic churches? (y/n): ");
            aposChoice = input.nextLine().toLowerCase();
            // Warning
            if (!aposChoice.equals("y") && !aposChoice.equals("n")) {
                System.out.println("You must write either y or n.");
            }
        } while (!aposChoice.equals("y") && !aposChoice.equals("n"));
        if (aposChoice.equals("y")) {
            setIsApostolic(true);
        }
        else {
            setIsApostolic(false);
        }
    }
}