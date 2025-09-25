package com.pluralsight;

public class Receipt {

    public static void main(String[] args) {

        // Step 3: Print and empty line and then declare and initialize some variables.
        System.out.println();

        // Declare and initialize a variable to store item name.
        String itemName = "book";

        // Declare and initialize a variable to store item price.
        double itemPrice = 4.99;

        // Declare and initialize a variable to store item quantity.
        int quantity = 3;

        // Build and print a message for the purchase.
        System.out.print("You bought " + quantity + " " + itemName);

        if (quantity > 1) {
            System.out.print("s");
        }

        System.out.println(" for $" + itemPrice * quantity);

    }

}
