public class dequeue1 {

    static int cap;
    static int front = -1;
    static int rear = -1;
    static int[] arr;

    dequeue1(int x) {
        cap = x;
        arr = new int[cap];
    }

    // INSERT AT FRONT
    public static void insertFront(int data) {

        // Queue full
        if ((rear + 1) % cap == front) {
            System.out.println("Overflow");
            return;
        }

        // First element
        if (front == -1) {
            front = 0;
            rear = 0;
        }

        // Move front backwards
        else {
            front = (front - 1 + cap) % cap;
        }

        arr[front] = data;
    }

    // INSERT AT REAR
    public static void insertRear(int data) {

        // Queue full
        if ((rear + 1) % cap == front) {
            System.out.println("Overflow");
            return;
        }

        // First element
        if (front == -1) {
            front = 0;
            rear = 0;
        }

        // Move rear forward
        else {
            rear = (rear + 1) % cap;
        }

        arr[rear] = data;
    }

    // DELETE FROM FRONT
    public static int deleteFront() {

        if (front == -1) {
            System.out.println("Underflow");
            return -1;
        }

        int x = arr[front];

        // Only one element
        if (front == rear) {
            front = -1;
            rear = -1;
        }

        // Move front forward
        else {
            front = (front + 1) % cap;
        }

        return x;
    }

    // DELETE FROM REAR
    public static int deleteRear() {

        if (front == -1) {
            System.out.println("Underflow");
            return -1;
        }

        int x = arr[rear];

        // Only one element
        if (front == rear) {
            front = -1;
            rear = -1;
        }

        // Move rear backwards
        else {
            rear = (rear - 1 + cap) % cap;
        }

        return x;
    }

    // DISPLAY
    public static void display() {

        if (front == -1) {
            System.out.println("Queue is empty");
            return;
        }

        int i = front;

        while (true) {

            System.out.print(arr[i] + " ");

            if (i == rear)
                break;

            i = (i + 1) % cap;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        dequeue1 q = new dequeue1(5);

        insertRear(10);
        insertRear(20);
        insertRear(30);

        display();

        insertFront(5);
        display();

        System.out.println("Deleted Front: " + deleteFront());
        display();

        System.out.println("Deleted Rear: " + deleteRear());
        display();
    }
}