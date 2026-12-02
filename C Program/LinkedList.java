
class LinkedList {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    Node head;
    int size = 0;

    // 1. Insert at beginning
    public void insertFirst(int data) {

        Node newNode = new Node(data);

        newNode.next = head;
        head = newNode;

        size++;
    }

    // 2. Insert at end
    public void insertLast(int data) {

        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            size++;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
        size++;
    }

    // 3. Insert at particular index (0-based)
    public void insertAt(int index, int data) {

        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException();
        }

        if (index == 0) {
            insertFirst(data);
            return;
        }

        Node newNode = new Node(data);
        Node temp = head;

        for (int i = 0; i < index - 1; i++) {
            temp = temp.next;
        }

        newNode.next = temp.next;
        temp.next = newNode;

        size++;
    }

    // 4. Delete first node
    public void deleteFirst() {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        head = head.next;
        size--;
    }

    // 5. Delete last node
    public void deleteLast() {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (head.next == null) {
            head = null;
            size--;
            return;
        }

        Node temp = head;

        while (temp.next.next != null) {
            temp = temp.next;
        }

        temp.next = null;
        size--;
    }

    // 6. Delete by value (first occurrence)
    public void deleteValue(int value) {

        if (head == null) {
            return;
        }

        if (head.data == value) {
            deleteFirst();
            return;
        }

        Node temp = head;

        while (temp.next != null &&
                temp.next.data != value) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Value not found");
            return;
        }

        temp.next = temp.next.next;
        size--;
    }

    // 7. Delete at particular index
    public void deleteAt(int index) {

        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }

        if (index == 0) {
            deleteFirst();
            return;
        }

        Node temp = head;

        for (int i = 0; i < index - 1; i++) {
            temp = temp.next;
        }

        temp.next = temp.next.next;
        size--;
    }

    // 8. Search an element
    public int search(int value) {

        Node temp = head;
        int index = 0;

        while (temp != null) {

            if (temp.data == value) {
                return index;
            }

            temp = temp.next;
            index++;
        }

        return -1;
    }

    // 9. Get element at index
    public int get(int index) {

        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }

        Node temp = head;

        for (int i = 0; i < index; i++) {
            temp = temp.next;
        }

        return temp.data;
    }

    // 10. Update element at index
    public void update(int index, int value) {

        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }

        Node temp = head;

        for (int i = 0; i < index; i++) {
            temp = temp.next;
        }

        temp.data = value;
    }

    // 11. Find length
    public int length() {
        return size;
    }

    // 12. Reverse linked list
    public void reverse() {

        Node prev = null;
        Node curr = head;

        while (curr != null) {

            Node nextNode = curr.next;

            curr.next = prev;

            prev = curr;
            curr = nextNode;
        }

        head = prev;
    }

    // 13. Find middle element
    public int middle() {

        if (head == null) {
            throw new IllegalStateException("List is empty");
        }

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;
        }

        return slow.data;
    }

    // 14. Display linked list
    public void display() {

        Node temp = head;

        while (temp != null) {

            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    // Main method
    public static void main(String[] args) {

        LinkedList list = new LinkedList();

        list.insertFirst(20);
        list.insertFirst(10);
        list.insertLast(30);
        list.insertLast(40);

        list.display();

        list.insertAt(2, 25);
        list.display();

        list.deleteFirst();
        list.display();

        list.deleteLast();
        list.display();

        list.deleteValue(25);
        list.display();

        System.out.println("Search 30: " + list.search(30));

        System.out.println("Element at index 1: " + list.get(1));

        System.out.println("Length: " + list.length());

        System.out.println("Middle: " + list.middle());

        list.reverse();
        System.out.print("Reversed: ");
        list.display();
    }
}
