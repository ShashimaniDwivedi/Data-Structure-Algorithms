class LL {
    Node head;

    class Node {
        Node next;
        int data;

        Node(int data) {
            this.data = data;
            next = null;
        }
    }

    public void insertAtBeg(int val) {
        Node newNode = new Node(val);

        newNode.next = head;
        head = newNode;
    }

    public void insertAtEnd(int val) {
        Node newNode = new Node(val);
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

    public int DeleteAtBeg() {
        if (head == null)
            return -1;
        int temp = head.data;
        head = head.next;
        return temp;
    }

    public int DeleteAtEnd() {
        if (head == null)
            return -1;

        if (head.next == null) {
            int data = head.data;
            head = null;
            return data;
        }
        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        int num = temp.next.data;
        temp.next = null;
        return num;
    }

    public int findMiddle() {
        if (head == null)
            return -1;

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow.data;
    }

    public void reverse() {
        Node curr = head;
        Node prev = null;
        while (curr != null) {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;

        }
        head = prev;
    }

    public void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

    }

    public static void main(String[] args) {
        LL l = new LL();

        l.insertAtEnd(10);
        l.insertAtEnd(20);
        l.insertAtEnd(30);
        l.insertAtEnd(40);
        l.insertAtEnd(50);

        l.reverse();
        l.print();
    }
}