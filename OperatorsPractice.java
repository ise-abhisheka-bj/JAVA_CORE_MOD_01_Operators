package com.jsp.Mod1.OperatorsPractice;

/**
 * Topic: Java Operators Classification
 * Purpose: Practical implementation of Unary, Binary, and Ternary operators.
 */
public class OperatorsPractice {

    public static void main(String[] args) {

        // --- 1. UNARY OPERATORS (++, --) ---
        int a = 10;
        int b = 10;
        // Post-increment (use then change) vs Pre-increment (change then use)
        System.out.println("Post-increment: " + (a++)); // Prints 10, then a becomes 11
        System.out.println("Pre-increment: " + (++b));  // b becomes 11, then prints 11

        // --- 2. BINARY OPERATORS ---
        
        // A. Arithmetic Operators (+, -, *, /, %)
        int x = 15, y = 4;
        System.out.println("Addition: " + (x + y));
        System.out.println("Modulus (Remainder): " + (x % y)); // Results in 3

        // B. Relational Operators (==, !=, >, <, >=, <=)
        System.out.println("Is x greater than y? " + (x > y));

        // C. Logical Operators (&&, ||, !)
        boolean val1 = true, val2 = false;
        System.out.println("Logical AND: " + (val1 && val2)); // false
        System.out.println("Logical OR: " + (val1 || val2));  // true

        // D. Assignment Operators (=, +=, -=, *=)
        int price = 500;
        price += 100; // Same as price = price + 100
        System.out.println("Updated Price: " + price);

        // --- 3. TERNARY OPERATOR (condition ? true : false) ---
        // Shorthand for if-else
        int marks = 75;
        String result = (marks >= 35) ? "Pass" : "Fail";
        System.out.println("Examination Result: " + result);
    }
}