import java.util.Scanner;

/**
 * 
 *
 * @author Rowan Cutler
 * @version 2.0
 * @DATE 11/13/2025 5:31PM
 * AI USAGE NOTICE:
 */
public class CarpetCostDemo {

    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        // --- Master Room Input ---
        
        // Ask for input for the first room
        System.out.print("Enter Room Name: ");
        String name1 = keyboard.nextLine(); 
        
        System.out.print("Enter room length: ");
        double length1 = keyboard.nextDouble(); 
        
        System.out.print("Enter room width: ");
        double width1 = keyboard.nextDouble(); 
        
        System.out.print("Enter cost per square foot: ");
        double cost1 = keyboard.nextDouble();

        // 1. Create a RoomSize temp object
        RoomSize temp = new RoomSize(name1, length1, width1);
        
        // 1. Create masterRoom using temp
        CarpetCost masterRoom = new CarpetCost(temp, cost1);

        // 2. Print masterRoom
        System.out.println(masterRoom + "\n");

        // 3. Clear the carriage return (REQUIRED)
        keyboard.nextLine(); 

        // --- Living Room Input ---

        // Ask for input for the second room
        System.out.print("Enter Room Name: ");
        String name2 = keyboard.nextLine(); 
        
        System.out.print("Enter room length: ");
        double length2 = keyboard.nextDouble(); 
        
        System.out.print("Enter room width: ");
        double width2 = keyboard.nextDouble(); 
        
        System.out.print("Enter cost per square foot: ");
        double cost2 = keyboard.nextDouble(); 

        // 4. Create livingRoom using inline RoomSize constructor call
        CarpetCost livingRoom = new CarpetCost(new RoomSize(name2, length2, width2), cost2);

        // 5. Print livingRoom
        System.out.println(livingRoom + "\n");
        
        keyboard.close();
    }
}