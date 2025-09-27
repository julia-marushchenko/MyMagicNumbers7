// Java program to find numbers dividable by 3 in range 0 - 1000

package com.numbers;

// Main class
public class Main {

    // Main method to run java program
    public static void main(String[] args) {

        // Creating array of numbers with length 1001
        int arr [] = new int [1001];

        // Loop to generate 1000 numbers from 0 to 1000
        for (int index = 0; index < 1001; index++) {

            // Filling the array with values
            arr [index] = index;
        }

        // Creating helping variable with value 1000
         int helpingNumber = 0;

        // Checking if number is dividable by 3
        do {

            // Condition
            if ((arr [helpingNumber] < 1001 & arr [helpingNumber] % 3 == 0)) {

                // Printing result to console
                System.out.println(arr [helpingNumber] + " can be divided by 3");

            } else {

                // Printing result to console
                System.out.println(arr [helpingNumber] + " cannot be divided by 3");

            }

            // Incrementing value of helpingNumber
            helpingNumber++;

        } while (helpingNumber < 1001);
    }
}