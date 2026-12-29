class binaryLL {

    Node head;

    // Node class
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Insert at end
    public void insert(int data) {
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

    // Find middle between start and end
    private Node findMiddle(Node start, Node end) {

        Node slow = start;
        Node fast = start;

        while (fast != end && fast.next != end) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    // Binary Search
    public boolean binarySearch(int target) {

        Node start = head;
        Node end = null;

        while (start != end) {

            Node mid = findMiddle(start, end);

            if (mid.data == target) {
                return true;
            }

            if (mid.data < target) {
                start = mid.next;
            } 
            else {
                end = mid;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        binaryLL list = new binaryLL();

        // List must be sorted
        list.insert(10);
        list.insert(20);
        list.insert(30);
        list.insert(40);
        list.insert(50);
        list.insert(60);

        int target = 40;

        if (list.binarySearch(target)) {
            System.out.println("Element found");
        } else {
            System.out.println("Element not found");
        }
    }
}