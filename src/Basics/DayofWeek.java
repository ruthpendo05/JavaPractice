package Basics;
import java.util.Scanner;
public class DayofWeek { // 1. The Class
    public static void main(String[] args) { // 2. The Main Method
        
        //int day = 4; // 3. You need a variable to check!
    	Scanner input = new Scanner(System.in);
        System.out.println("=== Day of the Week Finder ===\r\n"
        		+ "Please enter a number (1 - 7):");
        int day = input.nextInt();
        switch (day) { // 4. The Switch Statement
            
            case 4:
                System.out.println("You entered: 4");
                System.out.println("Today is Thursday 📅");
                break;
            
            case 5:
                System.out.println("You entered: 5");
                System.out.println("Today is Friday 📅");
                break;

            // ... your other cases go here ...

            default:
                System.out.println("Oops! ❌");
                System.out.println("The number does not match any day.");
        } // End of switch
    } // End of method
} // End of class