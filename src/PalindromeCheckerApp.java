public class PalindromeCheckerApp {

    public static final String APP_NAME = "Palindrome Checker App";
    public static final String APP_VERSION = "1.0";

    public static void main(String[] args) {
        displayWelcomeMessage();
        System.out.println("\nReady to process the next use case...");
    }

    public static void displayWelcomeMessage() {
        System.out.println("======================================");
        System.out.println("        " + APP_NAME);
        System.out.println("        Version: " + APP_VERSION);
        System.out.println("======================================");
        System.out.println("Welcome! This application checks if a string is a palindrome.");
    }
}