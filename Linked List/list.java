public class list {

    static Node head;

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static void insertAtBeg(int data) {
        Node newNode = new Node(data);

        newNode.next = head;
        head = newNode;
    }

    public static void insertAtEnd(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
    }

    public static void insertAtPos(int data, int idx) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node curr = head;
        int i = 1;
        while (i < idx - 1) {
            curr = curr.next;
            i++;
        }
        newNode.next = curr.next;
        curr.next = newNode;
    }

    public static int deleteAtBeg() {
        if (head != null) {
            int res = head.data;
            head = head.next;
            return res;
        }
        return -1;
    }

    public static int deleteAtEnd() {
        if (head != null) {
            Node temp = head;
            while (temp.next.next != null) {
                temp = temp.next;
            }
            int res = temp.next.data;
            temp.next = null;
            return res;
        }
        return -1;
    }

    public static int deleteAtPos(int idx) {

        if (head == null || idx < 1) {
            return -1;
        }

        if (idx == 1) {
            int deletedData = head.data;
            head = head.next;
            return deletedData;
        }

        Node temp = head;
        int i = 1;

        while (i < idx - 1) {

            if (temp.next == null) {
                return -1;
            }

            temp = temp.next;
            i++;
        }

        if (temp.next == null) {
            return -1;
        }

        int deletedData = temp.next.data;

        temp.next = temp.next.next;

        return deletedData;
    }

    public static void display() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    public static void main(String[] args) {

        insertAtBeg(10);
        insertAtEnd(20);
        insertAtEnd(30);
        insertAtEnd(40);
        insertAtEnd(50);
        insertAtPos(60, 2);
        // int a = deleteAtBeg();
        // int b = deleteAtBeg();
        // int c = deleteAtBeg();
        // int d = deleteAtBeg();
        // int e = deleteAtBeg();
        // int f = deleteAtBeg();
        // int g = deleteAtBeg();

        // System.out.println("Deleted element is : " + a);
        // System.out.println("Deleted element is : " + b);
        // System.out.println("Deleted element is : " + c);
        // System.out.println("Deleted element is : " + d);
        // System.out.println("Deleted element is : " + e);
        // System.out.println("Deleted element is : " + f);
        // System.out.println("Deleted element is : " + g);
        int a = deleteAtEnd();
        System.out.println("Deleted Element is : " + a);
        // deleteAtPos(2);
        // deleteAtPos(2);
        // deleteAtPos(2);
        // deleteAtPos(2);
        // deleteAtPos(2);
        // deleteAtPos(1);

        display();
    }
}