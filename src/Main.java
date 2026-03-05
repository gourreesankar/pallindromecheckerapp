import java.util.*;

// ===============================
// UC11: OOP Service Class
// ===============================
class PalindromeCheckerService {

    public boolean checkPalindrome(String input) {

        if (input == null || input.isEmpty())
            return false;

        input = input.toLowerCase().replaceAll("[^a-z0-9]", "");

        Stack<Character> stack = new Stack<>();

        for (char ch : input.toCharArray()) {
            stack.push(ch);
        }

        for (char ch : input.toCharArray()) {
            if (ch != stack.pop())
                return false;
        }

        return true;
    }
}

// ===============================
// MAIN APPLICATION
// ===============================
public class Main {

    public static final String APP_NAME = "Palindrome Checker App";
    public static final String APP_VERSION = "2.0";

    // Node class for UC8
    static class Node {
        char data;
        Node next;
        Node(char data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {

        displayWelcomeMessage();
        System.out.println("\nProcessing All Use Cases...\n");

        checkHardcodedPalindrome();           // UC2
        checkPalindromeUsingReverseLoop();    // UC3
        checkPalindromeUsingCharArray();      // UC4
        checkPalindromeUsingStack();          // UC5
        checkPalindromeUsingQueueAndStack();  // UC6
        checkPalindromeUsingDeque();          // UC7
        checkPalindromeUsingLinkedList();     // UC8
        checkPalindromeUsingRecursion();      // UC9
        checkCaseInsensitivePalindrome();     // UC10
        checkUsingOOPService();               // UC11
    }

    // UC1
    public static void displayWelcomeMessage() {
        System.out.println("======================================");
        System.out.println("        " + APP_NAME);
        System.out.println("        Version: " + APP_VERSION);
        System.out.println("======================================");
    }

    // UC2
    public static void checkHardcodedPalindrome() {
        String str = "madam";
        String reversed = new StringBuilder(str).reverse().toString();
        System.out.println("UC2: " + (str.equals(reversed)));
    }

    // UC3
    public static void checkPalindromeUsingReverseLoop() {
        String str = "racecar";
        String reversed = "";
        for (int i = str.length() - 1; i >= 0; i--)
            reversed += str.charAt(i);

        System.out.println("UC3: " + str.equals(reversed));
    }

    // UC4
    public static void checkPalindromeUsingCharArray() {
        String str = "level";
        char[] arr = str.toCharArray();
        int left = 0, right = arr.length - 1;
        boolean result = true;

        while (left < right) {
            if (arr[left] != arr[right]) {
                result = false;
                break;
            }
            left++;
            right--;
        }
        System.out.println("UC4: " + result);
    }

    // UC5
    public static void checkPalindromeUsingStack() {
        String str = "radar";
        Stack<Character> stack = new Stack<>();
        for (char ch : str.toCharArray())
            stack.push(ch);

        boolean result = true;
        for (char ch : str.toCharArray()) {
            if (ch != stack.pop()) {
                result = false;
                break;
            }
        }
        System.out.println("UC5: " + result);
    }

    // UC6
    public static void checkPalindromeUsingQueueAndStack() {
        String str = "civic";
        Queue<Character> queue = new LinkedList<>();
        Stack<Character> stack = new Stack<>();

        for (char ch : str.toCharArray()) {
            queue.add(ch);
            stack.push(ch);
        }

        boolean result = true;
        for (int i = 0; i < str.length(); i++) {
            if (!queue.remove().equals(stack.pop())) {
                result = false;
                break;
            }
        }
        System.out.println("UC6: " + result);
    }

    // UC7
    public static void checkPalindromeUsingDeque() {
        String str = "refer";
        Deque<Character> deque = new ArrayDeque<>();

        for (char ch : str.toCharArray())
            deque.addLast(ch);

        boolean result = true;
        while (deque.size() > 1) {
            if (!deque.removeFirst().equals(deque.removeLast())) {
                result = false;
                break;
            }
        }
        System.out.println("UC7: " + result);
    }

    // UC8
    public static void checkPalindromeUsingLinkedList() {
        String str = "noon";
        Node head = null, tail = null;

        for (char ch : str.toCharArray()) {
            Node newNode = new Node(ch);
            if (head == null)
                head = tail = newNode;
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

        Node prev = null;
        while (slow != null) {
            Node next = slow.next;
            slow.next = prev;
            prev = slow;
            slow = next;
        }

        Node first = head, second = prev;
        boolean result = true;
        while (second != null) {
            if (first.data != second.data) {
                result = false;
                break;
            }
            first = first.next;
            second = second.next;
        }
        System.out.println("UC8: " + result);
    }

    // UC9
    public static void checkPalindromeUsingRecursion() {
        String str = "malayalam";
        System.out.println("UC9: " + isRecursive(str, 0, str.length() - 1));
    }

    public static boolean isRecursive(String str, int start, int end) {
        if (start >= end)
            return true;
        if (str.charAt(start) != str.charAt(end))
            return false;
        return isRecursive(str, start + 1, end - 1);
    }

    // UC10
    public static void checkCaseInsensitivePalindrome() {
        String str = "A man a plan a canal Panama";
        String normalized = str.toLowerCase().replaceAll("[^a-z0-9]", "");

        int left = 0, right = normalized.length() - 1;
        boolean result = true;

        while (left < right) {
            if (normalized.charAt(left) != normalized.charAt(right)) {
                result = false;
                break;
            }
            left++;
            right--;
        }
        System.out.println("UC10: " + result);
    }

    // UC11
    public static void checkUsingOOPService() {
        PalindromeCheckerService service = new PalindromeCheckerService();
        String str = "Madam";
        System.out.println("UC11 (OOP Service): " + service.checkPalindrome(str));
    }
}