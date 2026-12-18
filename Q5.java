import java.util.Scanner;

class Q5 {

    static class Node {
        int val;
        Node next;
        Node prev;
    }

    static Node reverse(Node head) {
        Node temp = head;
        Node newHead = null;

        while (temp != null) {
            Node nextNode = temp.next;

            temp.next = temp.prev;
            temp.prev = nextNode;

            newHead = temp;
            temp = nextNode;
        }

        return newHead;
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

        head = reverse(head);

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
    }
}