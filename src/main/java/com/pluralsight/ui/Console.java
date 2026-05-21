package com.pluralsight.ui;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Console {

    private static final Scanner scanner = new Scanner(System.in);

    /**
     * Prompt for a date or datetime in ISO format.
     * @param prompt text to display
     * @param allowBlank true to accept blank and return null
     * @return the parsed double
     */
    public static Double promptForDouble(String prompt, boolean allowBlank) {
        while (true) {
            try {
                System.out.print(prompt);
                String result = scanner.nextLine().trim();
                if (allowBlank && result.isEmpty()) return null;

                return Double.parseDouble(result);
            } catch (Exception e) {
                System.out.println("Invalid double, please enter again");
            }
        }
    }

    /**
     * Prompt for a double value.
     * @param prompt text to display
     * @return the parsed double
     */
    public static double promptForDouble(String prompt){
        return promptForDouble(prompt, false);
    }

    /**
     * Prompt for a float value.
     * @param prompt text to display
     * @return the parsed float
     */
    public static float promptForFloat(String prompt) {
        System.out.print(prompt);
        float result =  scanner.nextFloat();
        scanner.nextLine();
        return result;

    }

    /**
     * Prompt for a string.
     * @param prompt text to display
     * @return the entered string
     */
    public static String promptForString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    public static Integer promptForInt(String prompt, boolean allowBlank) {
        while (true) {
            try {
                System.out.print(prompt);
                String result = scanner.nextLine().trim();
                if (allowBlank && result.isEmpty()) return null;

                return Integer.parseInt(result);
            } catch (Exception e) {
                System.out.println("Invalid double, please enter again");
            }
        }
    }

    /**
     * Prompt for an integer.
     * @param prompt text to display
     * @return the entered int
     */
    public static int promptForInt(String prompt) {
        return promptForInt(prompt, false);
    }
    
    /**
     * Prompt for an integer within a range.
     * @param prompt text to display
     * @param min minimum allowed value
     * @param max maximum allowed value
     * @return the selected int within [min,max]
     */
    public static int promptForInt(String prompt, int min, int max) {
        while (true) {
            try {
                Integer result = promptForInt(prompt, false);

                if (result >= min && result <= max) {
                    return result;
                } else {
                    System.out.printf("Invalid selection, please enter a number between %d and %d\n", min, max);
                }
            } catch (InputMismatchException e){
                System.out.print("Invalid selection, please enter a number: ");
            }
        }
    }

    /**
     * Prompt for a Yes/No answer.
     * @param prompt text to display
     * @return true for "YES" (case-insensitive), false otherwise
     */
    public static boolean promptForYesNo(String prompt) {
        System.out.print(prompt);
        String userInput = scanner.nextLine();
        return userInput.equalsIgnoreCase("YES");
    }

    /**
     * Prompt for a date or datetime in ISO format.
     * @param prompt text to display
     * @param allowBlank true to accept blank and return null
     * @return parsed LocalDateTime or null if blank allowed and entered
     */
    public static LocalDateTime promptForDateTime(String prompt, boolean allowBlank) {
        while (true) {
            try {
                System.out.print(prompt);
                String result =  scanner.nextLine().trim();
                if (allowBlank && result.isEmpty()) return null;

                if (result.contains(" ")) {
                   return LocalDateTime.parse(result.replace(" ", "T"), DateTimeFormatter.ISO_LOCAL_DATE_TIME);
                } else {
                    return LocalDate.parse(result, DateTimeFormatter.ISO_LOCAL_DATE).atStartOfDay();
                }
            } catch (Exception e){
                System.out.println("Invalid date, please enter again");
            }
        }
    }

    /**
     * Prompt for a date or datetime (required).
     * @param prompt text to display
     * @return parsed LocalDateTime
     */
    public static LocalDateTime promptForDateTime(String prompt) {
        return promptForDateTime(prompt, false);
    }

    public static String promptForStringInSet(String prompt, Set<String> set) {
        String allowed = String.join(", ", set);
        String result;
        while (true) {
            System.out.print(prompt);
            result = scanner.nextLine().trim();
            if (set.contains(result)) break;
            System.out.println("Invalid input. Please only enter " + allowed);
        }
        return result;
    }

    public static int promptForIndexOptions(String prompt, String[] options) {
        for (int i = 0; i < options.length; ++i) {
            System.out.printf("(%d) %-25s", i + 1, options[i]);
        }
        System.out.println();
        return Console.promptForInt(prompt, 1, options.length);
    }
}