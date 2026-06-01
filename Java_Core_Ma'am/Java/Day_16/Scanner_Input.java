/*
// Second Example
// The Scanner class is used to take input from the user in Java.
*/

package Day_16;

import java.util.Scanner;

public class Scanner_Input {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in); // Creating Scanner Object
        
        System.out.print("Enter the Number: ");
        int i = s.nextInt();  // Taking input from user
        
        System.out.println("The number is " + i);
        s.close();  // Closing the scanner
    }
}
