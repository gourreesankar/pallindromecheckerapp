import java.util.Stack;

public class PalindromeCheckerApp {

    public static final String APP_NAME = "Palindrome Checker App";
    public static final String APP_VERSION = "1.0";

    public static void main(String[] args) {

        // UC1: Display welcome message
        displayWelcomeMessage();

        System.out.println("\nReady to process the next use case...");

        // UC2
        checkHardcodedPalindrome();

        // UC3
        checkPalindromeUsingReverseLoop();

        // UC4
        checkPalindromeUsingCharArray();

        // UC5
        checkPalindromeUsingStack();
    }

    // UC1: Display application details
    public static void displayWelcomeMessage() {
        System.out.println("======================================");
        System.out.println("        " + APP_NAME);
        System.out.println("        Version: " + APP_VERSION);
        System.out.println("======================================");
        System.out.println("Welcome! This application checks if a string is a palindrome.");
    }

    // UC2: Hardcoded palindrome using StringBuilder
    public static void checkHardcodedPalindrome() {
        String hardcoded = "madam";
        String reversed = new StringBuilder(hardcoded).reverse().toString();

        if (hardcoded.equals(reversed)) {
            System.out.println("\nUC2 Result: \"" + hardcoded + "\" is a palindrome.");
        } else {
            System.out.println("\nUC2 Result: \"" + hardcoded + "\" is NOT a palindrome.");
        }
    }

    // UC3: Palindrome using string reverse loop
    public static void checkPalindromeUsingReverseLoop() {
        String original = "racecar";
        String reversed = "";

        for (int i = original.length() - 1; i >= 0; i--) {
            reversed += original.charAt(i);
        }

        if (original.equals(reversed)) {
            System.out.println("\nUC3 Result: \"" + original + "\" is a palindrome.");
        } else {
            System.out.println("\nUC3 Result: \"" + original + "\" is NOT a palindrome.");
        }
    }

    // UC4: Palindrome using Character Array and Two-Pointer Technique
    public static void checkPalindromeUsingCharArray() {
        String input = "level";
        char[] chars = input.toCharArray();

        int left = 0;
        int right = chars.length - 1;
        boolean isPalindrome = true;

        while (left < right) {
            if (chars[left] != chars[right]) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }

        if (isPalindrome) {
            System.out.println("\nUC4 Result: \"" + input + "\" is a palindrome.");
        } else {
            System.out.println("\nUC4 Result: \"" + input + "\" is NOT a palindrome.");
        }
    }

    // UC5: Palindrome using Stack (LIFO Principle)
    public static void checkPalindromeUsingStack() {

        String input = "radar";
        Stack<Character> stack = new Stack<>();

        // Push characters into stack
        for (int i = 0; i < input.length(); i++) {
            stack.push(input.charAt(i));
        }

        boolean isPalindrome = true;

        // Pop characters and compare
        for (int i = 0; i < input.length(); i++) {
            char poppedChar = stack.pop();

            if (input.charAt(i) != poppedChar) {
                isPalindrome = false;
                break;
            }
        }

        if (isPalindrome) {
            System.out.println("\nUC5 Result: \"" + input + "\" is a palindrome.");
        } else {
            System.out.println("\nUC5 Result: \"" + input + "\" is NOT a palindrome.");
        }
    }
}