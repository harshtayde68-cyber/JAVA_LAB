import java.util.Scanner;

class Q8 {

    static class Node {
        int val;
        Node next;
        Node prev;
    }

    static boolean isPalindrome(Node head, Node tail) {
        Node left = head;
        Node right = tail;

        while (left != right && left.next != right) {
            if (left.val != right.val) {
                return false;
            }

            left = left.next;
            right = right.prev;
        }

        return left.val == right.val;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        for (int i = 0; i < n; i++) {
            Node newNode = new Node();
            newNode.val = sc.nextInt();

            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        if (head == null || isPalindrome(head, tail)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}