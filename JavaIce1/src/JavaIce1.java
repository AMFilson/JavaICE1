import java.util.Scanner;

/**
 * Filename: JavaIce1.java
 * Author: Andrew Filson
 * Date: Jan 29th 2026
 * Desc: An exercise exploring and applying the variety of skills so far learned in OOP
 */
// Importing scanner tool
import java.util.Scanner;

public class JavaIce1 {
  public static void main(String[] args){
    /**
     * Instructions: -	Your program will start by displaying a welcome message
     * that includes your name and banner id (Student ID) in one line.
     *
     * -	Your program will then display another line that displays your favorite quote
     * (can be from a movie, book, or famous person),
     * you also need to mention its source in the same line.
     *
     * -	Your program will then ask the user for a numeric input (can be decimal or non-decimal),
     * read the value, save it in a variable then print out a meaningful message
     * displaying the value that it just read from the user.
     */
    System.out.println("Welcome to Andrew's first official Java exercise!");
    //Creating scanner tool
    Scanner firstScanner = new Scanner(System.in);
    //Creating variable for userName
    String userName;
    System.out.print("Please enter in a user name: ");
    userName = firstScanner.nextLine();
    //Creating variable for bannerID
    int bannerID;
    System.out.print("\nPlease enter in a banner ID: ");
    bannerID = firstScanner.nextInt();
    //Creating variable for numericInput
    double numericInput;
    System.out.print("\nPlease enter in any random number you wish: ");
    numericInput = firstScanner.nextDouble();

    //My favorite quote
    final String MY_FAV_QUOTE = "I and my Father are One - Jesus Christ (John 10:30)";

    //Final output message displaying all user inserted data, quote, and a meaningful message for the random number
    System.out.printf("Your name is %s with the banner ID %d", userName, bannerID);
    System.out.printf("\nI believe in God, my favorite quote inspired by my faith is %s", MY_FAV_QUOTE);
    System.out.printf("\nDid you know the number you entered: %f is also my favorite number?", numericInput);

  }
}
