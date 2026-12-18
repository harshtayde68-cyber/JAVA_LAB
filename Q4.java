import java.util.Scanner;

class Q4 {

    static class Node {
        int val;
        Node next;
        Node prev;
    }

    static Node deleteAtPosition(Node head, int k) {
        Node temp = head;
        int count = 1;

        while (count < k) {
            temp = temp.next;
            count++;
        }

        if (temp.prev != null) {
            temp.prev.next = temp.next;
        } else {
            head = temp.next;
        }

        if (temp.next != null) {
            temp.next.prev = temp.prev;
        }

        return head;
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

        int k = sc.nextInt();

        head = deleteAtPosition(head, k);

        Node temp = head;

        if (head == null) {
            System.out.println("Empty");
        }

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
    }
}