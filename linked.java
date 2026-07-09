class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class linked {
    static Node head = null;

    static void insert(int data) {
        Node newNode = new Node(data);

        newNode.next = head;
        head = newNode;t
    }

    static void display() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    public static void main(String[] args) {
        insert(5);
        insert(4);
        insert(3);

        display();
    }
}
