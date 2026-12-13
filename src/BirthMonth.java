
import java.util.Scanner;

public class BirthMonth
{
    public static void main(String[] args)
    {
        // Create a Scanner to read from the console
        // Declare birthMonth
        // Prompt the user to enter their birth month (1 - 12)
        // If the input is a valid int
        //     Read birthMonth
        //     If birthMonth is from 1 to 12 inclusive
        //         Echo "Your birth month is: N"
        //     Else
        //         Output "You entered an incorrect month value: N"
        //     End if
        // Else
        //     Read the bad input as a String and tell the user to run again
        // End if

        Scanner in = new Scanner(System.in);
        int birthMonth = 0;
        String trash = "";

        System.out.print("Enter your birth month (1 - 12): ");

        if (in.hasNextInt())
        {
            birthMonth = in.nextInt();
            in.nextLine(); // clear the buffer

            if (birthMonth >= 1 && birthMonth <= 12)
            {
                System.out.println("Your birth month is: " + birthMonth);
            }
            else
            {
                System.out.println("You entered an incorrect month value: " + birthMonth);
            }
        }
        else
        {
            trash = in.nextLine();
            System.out.println("You entered an incorrect month value: " + trash);
            System.out.println("Run the program again and enter a whole number from 1 to 12!");
        }
    }
}