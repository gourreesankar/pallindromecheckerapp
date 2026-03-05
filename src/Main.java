import java.util.*;

// ===============================
// UC11 - OOP Service
// ===============================
class PalindromeService {
    public boolean check(String input) {
        input = input.toLowerCase().replaceAll("[^a-z0-9]", "");
        Stack<Character> stack = new Stack<>();
        for (char c : input.toCharArray()) stack.push(c);
        for (char c : input.toCharArray())
            if (c != stack.pop()) return false;
        return true;
    }
}

// ===============================
// UC12 - Strategy Pattern
// ===============================
interface PalindromeStrategy {
    boolean checkPalindrome(String input);
}

class StackStrategy implements PalindromeStrategy {
    public boolean checkPalindrome(String input) {
        input = input.toLowerCase().replaceAll("[^a-z0-9]", "");
        Stack<Character> stack = new Stack<>();
        for (char c : input.toCharArray()) stack.push(c);
        for (char c : input.toCharArray())
            if (c != stack.pop()) return false;
        return true;
    }
}

class DequeStrategy implements PalindromeStrategy {
    public boolean checkPalindrome(String input) {
        input = input.toLowerCase().replaceAll("[^a-z0-9]", "");
        Deque<Character> dq = new ArrayDeque<>();
        for (char c : input.toCharArray()) dq.addLast(c);
        while (dq.size() > 1)
            if (!dq.removeFirst().equals(dq.removeLast())) return false;
        return true;
    }
}

class PalindromeContext {
    private PalindromeStrategy strategy;
    public PalindromeContext(PalindromeStrategy strategy) {
        this.strategy = strategy;
    }
    public void setStrategy(PalindromeStrategy strategy) {
        this.strategy = strategy;
    }
    public boolean execute(String input) {
        return strategy.checkPalindrome(input);
    }
}

// ===============================
// MAIN CLASS
// ===============================
public class Main {

    static class Node {
        char data;
        Node next;
        Node(char data) { this.data = data; }
    }

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("Palindrome Checker App (UC1–UC13)");
        System.out.println("======================================");

        checkUC2();
        checkUC3();
        checkUC4();
        checkUC5();
        checkUC6();
        checkUC7();
        checkUC8();
        checkUC9();
        checkUC10();
        checkUC11();
        checkUC12();
        checkUC13();
    }

    // UC2
    static void checkUC2() {
        String s = "madam";
        System.out.println("UC2: " + s.equals(new StringBuilder(s).reverse().toString()));
    }

    // UC3
    static void checkUC3() {
        String s = "racecar", r = "";
        for (int i = s.length() - 1; i >= 0; i--) r += s.charAt(i);
        System.out.println("UC3: " + s.equals(r));
    }

    // UC4
    static void checkUC4() {
        String s = "level";
        int l = 0, r = s.length() - 1;
        boolean result = true;
        while (l < r)
            if (s.charAt(l++) != s.charAt(r--)) { result = false; break; }
        System.out.println("UC4: " + result);
    }

    // UC5
    static void checkUC5() {
        String s = "radar";
        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) stack.push(c);
        boolean result = true;
        for (char c : s.toCharArray())
            if (c != stack.pop()) { result = false; break; }
        System.out.println("UC5: " + result);
    }

    // UC6
    static void checkUC6() {
        String s = "civic";
        Queue<Character> q = new LinkedList<>();
        Stack<Character> st = new Stack<>();
        for (char c : s.toCharArray()) { q.add(c); st.push(c); }
        boolean result = true;
        for (int i = 0; i < s.length(); i++)
            if (!q.remove().equals(st.pop())) { result = false; break; }
        System.out.println("UC6: " + result);
    }

    // UC7
    static void checkUC7() {
        String s = "refer";
        Deque<Character> dq = new ArrayDeque<>();
        for (char c : s.toCharArray()) dq.addLast(c);
        boolean result = true;
        while (dq.size() > 1)
            if (!dq.removeFirst().equals(dq.removeLast())) { result = false; break; }
        System.out.println("UC7: " + result);
    }

    // UC8
    static void checkUC8() {
        String s = "noon";
        Node head = null, tail = null;
        for (char c : s.toCharArray()) {
            Node n = new Node(c);
            if (head == null) head = tail = n;
            else { tail.next = n; tail = n; }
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
        while (second != null)
            if (first.data != second.data) { result = false; break; }
            else { first = first.next; second = second.next; }
        System.out.println("UC8: " + result);
    }

    // UC9
    static void checkUC9() {
        String s = "malayalam";
        System.out.println("UC9: " + recursiveCheck(s, 0, s.length() - 1));
    }

    static boolean recursiveCheck(String s, int start, int end) {
        if (start >= end) return true;
        if (s.charAt(start) != s.charAt(end)) return false;
        return recursiveCheck(s, start + 1, end - 1);
    }

    // UC10
    static void checkUC10() {
        String s = "A man a plan a canal Panama";
        String n = s.toLowerCase().replaceAll("[^a-z0-9]", "");
        int l = 0, r = n.length() - 1;
        boolean result = true;
        while (l < r)
            if (n.charAt(l++) != n.charAt(r--)) { result = false; break; }
        System.out.println("UC10: " + result);
    }

    // UC11
    static void checkUC11() {
        PalindromeService service = new PalindromeService();
        System.out.println("UC11 (OOP Service): " + service.check("Madam"));
    }

    // UC12
    static void checkUC12() {
        String input = "A man a plan a canal Panama";
        PalindromeContext context = new PalindromeContext(new StackStrategy());
        System.out.println("UC12 Stack Strategy: " + context.execute(input));
        context.setStrategy(new DequeStrategy());
        System.out.println("UC12 Deque Strategy: " + context.execute(input));
    }

    // UC13 - Performance Comparison
    static void checkUC13() {
        String input = "A man a plan a canal Panama";
        input = input.toLowerCase().replaceAll("[^a-z0-9]", "");

        long start1 = System.nanoTime();
        new StringBuilder(input).reverse().toString().equals(input);
        long time1 = System.nanoTime() - start1;

        long start2 = System.nanoTime();
        int l = 0, r = input.length() - 1;
        while (l < r) { if (input.charAt(l++) != input.charAt(r--)) break; }
        long time2 = System.nanoTime() - start2;

        System.out.println("UC13 Performance:");
        System.out.println("Reverse Method Time: " + time1 + " ns");
        System.out.println("Two Pointer Time: " + time2 + " ns");
    }
}