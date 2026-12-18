import java.util.Scanner;

class Q2 {

    static class Node {
        int data;
        Node next;
        Node prev;

        Node(int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    // Insert at beginning
    static Node insertBeginning(Node head, int x) {

        Node newNode = new Node(x);

        newNode.next = head;

        if (head != null) {
            head.prev = newNode;
        }

        head = newNode;

        return head;
    }

    // Insert at end
    static Node insertEnd(Node head, int y) {

        Node newNode = new Node(y);

        if (head == null) {
            return newNode;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
        newNode.prev = temp;

        return head;
    }

    // Print linked list
    static void display(Node head) {

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        Node head = null;
        Node tail = null;

        // Create doubly linked list
        for (int i = 0; i < n; i++) {
            Node newNode = new Node(scanner.nextInt());

            if (head == null) {
                head = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
            }

            tail = newNode;
        }

        int x = scanner.nextInt();
        int y = scanner.nextInt();

        head = insertBeginning(head, x);
        head = insertEnd(head, y);

        display(head);
    }
}