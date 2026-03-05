import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Deque;
import java.util.ArrayDeque;

public class Main {

    public static final String APP_NAME = "Palindrome Checker App";
    public static final String APP_VERSION = "1.0";

    // Node class for UC8
    static class Node {
        char data;
        Node next;

        Node(char data) {
            this.data = data;
            this.next = null;
        }
    }

    public static void main(String[] args) {

        displayWelcomeMessage();
        System.out.println("\nReady to process the next use case...");

        checkHardcodedPalindrome();           // UC2
        checkPalindromeUsingReverseLoop();    // UC3
        checkPalindromeUsingCharArray();      // UC4
        checkPalindromeUsingStack();          // UC5
        checkPalindromeUsingQueueAndStack();  // UC6
        checkPalindromeUsingDeque();          // UC7
        checkPalindromeUsingLinkedList();     // UC8
        checkPalindromeUsingRecursion();      // UC9
        checkCaseInsensitivePalindrome();     // UC10
    }

    // UC1
    public static void displayWelcomeMessage() {
        System.out.println("======================================");
        System.out.println("        " + APP_NAME);
        System.out.println("        Version: " + APP_VERSION);
        System.out.println("======================================");
        System.out.println("Welcome! This application checks if a string is a palindrome.");
    }

    // UC2
    public static void checkHardcodedPalindrome() {
        String hardcoded = "madam";
        String reversed = new StringBuilder(hardcoded).reverse().toString();

        System.out.println("\nUC2 Result: \"" + hardcoded + "\" is "
                + (hardcoded.equals(reversed) ? "" : "NOT ") + "a palindrome.");
    }

    // UC3
    public static void checkPalindromeUsingReverseLoop() {
        String original = "racecar";
        String reversed = "";

        for (int i = original.length() - 1; i >= 0; i--) {
            reversed += original.charAt(i);
        }

        System.out.println("\nUC3 Result: \"" + original + "\" is "
                + (original.equals(reversed) ? "" : "NOT ") + "a palindrome.");
    }

    // UC4
    public static void checkPalindromeUsingCharArray() {
        String input = "level";
        char[] chars = input.toCharArray();

        int left = 0, right = chars.length - 1;
        boolean isPalindrome = true;

        while (left < right) {
            if (chars[left] != chars[right]) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }

        System.out.println("\nUC4 Result: \"" + input + "\" is "
                + (isPalindrome ? "" : "NOT ") + "a palindrome.");
    }

    // UC5
    public static void checkPalindromeUsingStack() {
        String input = "radar";
        Stack<Character> stack = new Stack<>();

        for (char ch : input.toCharArray()) {
            stack.push(ch);
        }

        boolean isPalindrome = true;
        for (char ch : input.toCharArray()) {
            if (ch != stack.pop()) {
                isPalindrome = false;
                break;
            }
        }

        System.out.println("\nUC5 Result: \"" + input + "\" is "
                + (isPalindrome ? "" : "NOT ") + "a palindrome.");
    }

    // UC6
    public static void checkPalindromeUsingQueueAndStack() {
        String input = "civic";
        Queue<Character> queue = new LinkedList<>();
        Stack<Character> stack = new Stack<>();

        for (char ch : input.toCharArray()) {
            queue.add(ch);
            stack.push(ch);
        }

        boolean isPalindrome = true;
        for (int i = 0; i < input.length(); i++) {
            if (!queue.remove().equals(stack.pop())) {
                isPalindrome = false;
                break;
            }
        }

        System.out.println("\nUC6 Result: \"" + input + "\" is "
                + (isPalindrome ? "" : "NOT ") + "a palindrome.");
    }

    // UC7
    public static void checkPalindromeUsingDeque() {
        String input = "refer";
        Deque<Character> deque = new ArrayDeque<>();

        for (char ch : input.toCharArray()) {
            deque.addLast(ch);
        }

        boolean isPalindrome = true;
        while (deque.size() > 1) {
            if (!deque.removeFirst().equals(deque.removeLast())) {
                isPalindrome = false;
                break;
            }
        }

        System.out.println("\nUC7 Result: \"" + input + "\" is "
                + (isPalindrome ? "" : "NOT ") + "a palindrome.");
    }

    // UC8
    public static void checkPalindromeUsingLinkedList() {
        String input = "noon";

        Node head = null, tail = null;

        for (char ch : input.toCharArray()) {
            Node newNode = new Node(ch);
            if (head == null) head = tail = newNode;
            else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        Node prev = null, current = slow;
        while (current != null) {
            Node nextNode = current.next;
            current.next = prev;
            prev = current;
            current = nextNode;
        }

        Node firstHalf = head, secondHalf = prev;
        boolean isPalindrome = true;

        while (secondHalf != null) {
            if (firstHalf.data != secondHalf.data) {
                isPalindrome = false;
                break;
            }
            firstHalf = firstHalf.next;
            secondHalf = secondHalf.next;
        }

        System.out.println("\nUC8 Result: \"" + input + "\" is "
                + (isPalindrome ? "" : "NOT ") + "a palindrome.");
    }

    // UC9
    public static void checkPalindromeUsingRecursion() {
        String input = "malayalam";
        boolean isPalindrome = isPalindromeRecursive(input, 0, input.length() - 1);

        System.out.println("\nUC9 Result: \"" + input + "\" is "
                + (isPalindrome ? "" : "NOT ") + "a palindrome.");
    }

    public static boolean isPalindromeRecursive(String str, int start, int end) {
        if (start >= end)
            return true;

        if (str.charAt(start) != str.charAt(end))
            return false;

        return isPalindromeRecursive(str, start + 1, end - 1);
    }

    // UC10
    public static void checkCaseInsensitivePalindrome() {
        String input = "A man a plan a canal Panama";

        String normalized = input.toLowerCase();
        normalized = normalized.replaceAll("[^a-z0-9]", "");

        int left = 0, right = normalized.length() - 1;
        boolean isPalindrome = true;

        while (left < right) {
            if (normalized.charAt(left) != normalized.charAt(right)) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }

        System.out.println("\nUC10 Result: \"" + input + "\" is "
                + (isPalindrome ? "" : "NOT ")
                + "a palindrome (ignoring case & spaces).");
    }
}