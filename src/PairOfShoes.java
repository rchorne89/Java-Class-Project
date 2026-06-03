// Programmer:		Robert Christain Horne
// Date:			September 22, 2024
// Program Name:	Ch. 1-3 Prog
// Chapter:			Chapter 1-3
// Description:		Create a program using IntelliJ to get and display basic information about 3 pairs of shoes.
//					There will be 2 classes in the program - a Main class, and a PairOfShoes class.
import java.util.Scanner;

public class PairOfShoes {
    // Standard scanner object.
    Scanner scnr = new Scanner(System.in);
    // Private fields for the brand name of the shoes, the size of the shoes,
    // and the color of the shoes.
    private String userShoeColor;
    private String userShoeBrand;
    private double userShoeSize;

    // Setters and Getters

    // Sets the shoe brand to the object in Main class.
    public void setShoeBrand() {
        System.out.print("Enter the brand name of the shoes: ");
        userShoeBrand = scnr.nextLine();
    }

    // Sets the shoe brand assigned to the object in Main class.
    public String getShoeBrand() {
        return userShoeBrand;
    }

    // Sets the shoe color to the object in Main class.
    public void setShoeColor(){
        System.out.print("Enter the color of the shoes: ");
        userShoeColor = scnr.nextLine();
    }

    // Gets the shoe color assigned to the object in Main class.
    public String getShoeColor() {
        return userShoeColor;
    }

    // Sets the shoe size to the object in Main class.
    public void setShoeSize(){
        System.out.print("Enter the size of the shoes: ");
        userShoeSize = scnr.nextDouble();
    }

    // Sets the shoe size assigned to the object in Main class.
    public double getShoeSize(){
        return userShoeSize;
    }

    // Prints the brand name of the shoes, the size of the shoes,
    // and the color of the shoes assigned to the object in Main class.
    public void printAll(){
        System.out.print(userShoeColor + " " + userShoeBrand + " size " + userShoeSize);
    }
}
