// Programmer:		Robert Christain Horne
// Date:			September 22, 2024
// Program Name:	Ch. 1-3 Prog
// Chapter:			Chapter 1-3
// Description:		Create a program using IntelliJ to get and display basic information about 3 pairs of shoes.
//					There will be 2 classes in the program - a Main class, and a PairOfShoes class.

public class Main {
    public static void main(String[] args) {
        // Creates three shoe objects for the program.
        PairOfShoes newShoes1 = new PairOfShoes();
        PairOfShoes newShoes2 = new PairOfShoes();
        PairOfShoes newShoes3 = new PairOfShoes();

        // Sets the brand name of the shoes, the size of the shoes, and the color of the shoes
        // to the first object.
        newShoes1.setShoeBrand();
        newShoes1.setShoeColor();
        newShoes1.setShoeSize();
        // Blank Line
        System.out.println();

        // Sets the brand name of the shoes, the size of the shoes, and the color of the shoes
        // to the second object.
        newShoes2.setShoeBrand();
        newShoes2.setShoeColor();
        newShoes2.setShoeSize();
        // Blank Line
        System.out.println();

        // Sets the brand name of the shoes, the size of the shoes, and the color of the shoes
        // to the third object.
        newShoes3.setShoeBrand();
        newShoes3.setShoeColor();
        newShoes3.setShoeSize();
        // Blank Line
        System.out.println();

        // Prints the sentence while also getting and printing all the object information for
        // the first object. New line after each sentence.
        System.out.print("I have a pair of ");
        newShoes1.printAll();
        System.out.println(" shoes.");

        // Prints the sentence while also getting and printing all the object information for
        // the second object. New line after each sentence.
        System.out.print("My wife has a pair of ");
        newShoes2.printAll();
        System.out.println(" shoes that she really likes.");

        // Prints the sentence while also getting and printing all the object information for
        // the third object. New line after each sentence.
        System.out.print("My kid wears a pair of ");
        newShoes3.printAll();
        System.out.println(" sneakers.");
        // Blank Line
        System.out.println();

        // Prints out the sentences while getting
        // the shoe brand from object 1 and the shoe color from object 2.
        System.out.println("At least one pair of shoes is " + newShoes1.getShoeBrand() );
        System.out.println("and 1 is " + newShoes2.getShoeColor() + ".");
        // Prints out the sentence while getting the shoe size from object 3.
        System.out.println("Someone wears a size " + newShoes3.getShoeSize() + " shoe.");
        // Blank Line
        System.out.println();
    }
}