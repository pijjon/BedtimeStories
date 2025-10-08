package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.function.DoubleToIntFunction;

public class BedtimeStories {
    public static Scanner myScanner = new Scanner(System.in);

    public static void main(String[] args) {

    }

    public static void readStory(String story) {
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(story))) {

        }
        catch (IOException e) {

        }
    }

    public static String askUserStr(String question) {
        String output = null;
        try {
            System.out.println(question);
            output = myScanner.nextLine();
        } catch (InputMismatchException e) {
            System.out.println("Wrong input!");
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("Something went wrong");
        }
        return output;
    }
}
