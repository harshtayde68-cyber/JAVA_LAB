/*import java.util.Scanner;

class Q3 {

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

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        // Create doubly linked list
        for (int i = 0; i < n; i++) {
            Node newNode = new Node(sc.nextInt());

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        int k = sc.nextInt();

        // Find K-th node
        Node temp = head;

        for (int i = 1; i < k; i++) {
            temp = temp.next;
        }

        // Update previous node
        if (temp.prev != null) {
            temp.prev.next = temp.next;
        } else {
            head = temp.next;
        }

        // Update next node
        if (temp.next != null) {
            temp.next.prev = temp.prev;
        } else {
            tail = temp.prev;
        }

        // Check if list is empty
        if (head == null) {
            System.out.println("Empty");
            return;
        }

        // Print forward
        temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();

        // Print backward
        temp = tail;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
    }
}
*/


import java.util.Scanner;
class Node{
    int val;
    Node next;
    Node prev;
     Node(int val) {
        this.val = val;
    }
}
class Q3{
    static void insertAfter(Node head,int k, int x){
        Node temp = head;
        int count = 1;
        while(count < k){
            temp = temp.next;
            count++;
        }
        Node newNode = new Node(x);

        newNode.next = temp.next;
        newNode.prev = temp;
        if(temp.next != null){
            temp.next.prev = newNode;
        }
        temp.next = newNode;
    }
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        for (int i = 0; i < n; i++) {
            Node newNode = new Node(sc.nextInt());

            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        int k = sc.nextInt();
        int x = sc.nextInt();

        insertAfter(head, k, x);

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        sc.close();
    }
}