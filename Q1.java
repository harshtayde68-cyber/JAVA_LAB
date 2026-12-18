class Node{
    int val;
    Node next;
    Node prev;
    
    Node(int val){
        this.val = val;
        this.next = null;
        this.prev = null;
    }
}
public class Q1 {
    public static void main(String[] args){
        Node first = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30);

        first.next = second;
        second.prev = first;

        second.next = third;
        third.prev = second;

        Node head = first;
        Node tail = third;

        System.out.println("Forward Traversal:");
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }

        // Backward traversal
        System.out.println("\nBackward:");
        temp = tail;

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.prev;
        }
    }
}