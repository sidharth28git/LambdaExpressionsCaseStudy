package com.crimsonlogic.lambdaexp;

import com.crimsonlogic.Interfaces.StringHandling.StringHandlingMethods;

import java.util.Scanner;

public class StringHandlingImpl {
    public StringHandlingMethods shm = (str1, str2) -> {
        String choice;
        Scanner sc = new Scanner(System.in);
        System.out.println("Choose an operation: 1. Concatenate 2. Compare 3. Check if equal");
        choice = sc.nextLine();
        switch (choice) {
            case "Concatenate":
                System.out.println("Concatenated String: " + str1 + str2);
                break;
            case "Compare":
                int comparisonResult = str1.compareTo(str2);
                if (comparisonResult < 0) {
                    System.out.println("\"" + str1 + "\" is less than \"" + str2 + "\"");
                } else if (comparisonResult > 0) {
                    System.out.println("\"" + str1 + "\" is greater than \"" + str2 + "\"");
                } else {
                    System.out.println("both are equal");
                }
            case "equal":
                if (str1.equals(str2)) {
                    System.out.println("Both strings are equal.");
                } else {
                    System.out.println("Strings are not equal.");
                }
        }
    };
}
