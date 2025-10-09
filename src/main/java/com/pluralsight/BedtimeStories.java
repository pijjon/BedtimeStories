package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.function.DoubleToIntFunction;

public class BedtimeStories {
    public static Scanner myScanner = new Scanner(System.in); // declare static scanner

    public static void main(String[] args) {

        // prompt user for story file selection
        String story = askUserStr("""
                What story would you like me to read?
                
                Type the file name of one of the following:
                goldilocks.txt
                hansel_and_gretel.txt
                mary_had_a_little_lamb.txt
                """);

        // invoke readStory and pass in the name of the story file
        readStory(story);
    }

    // method to read story after being provided a file name
    public static void readStory(String story) {
        // initialize BufferedReader in try with resources
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(story))) {
            String storyLine; // declare storyLine

            int lineNum = 1; // counter for displaying line number

            // display each line of the story
            while ((storyLine = bufferedReader.readLine()) != null) {
                System.out.println(lineNum++ + ". " + storyLine);
            }
        }
        catch (IOException e) {
            e.printStackTrace();
            System.out.println("Something went wrong when reading the file");
        }
    }

    // method for prompting user for string input
    public static String askUserStr(String question) {
        while (true) { // keep trying until a nonempty response is provided
            System.out.println(question);
            try {
                String response = myScanner.nextLine().trim();
                if (!response.isEmpty()) {
                    return response;
                }
                else {
                    System.out.println("Please provide a nonempty response");
                }
            }
            catch (IllegalStateException | NoSuchElementException e) { // apparently best practice to catch these either if scanner is closed or if System.in is closed
                e.printStackTrace();
                System.out.println("Something went wrong!");
            }
        }
    }
}
