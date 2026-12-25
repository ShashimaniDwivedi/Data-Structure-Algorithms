/* class MyThread extends Thread {

    public void run() {
        System.out.println("Thread is running");
    }
}

public class Main {
    public static void main(String[] args) {

        MyThread t = new MyThread();

        t.start();
    }
} */
//Advantage of Runnable over Thread we can impl multiple interface
class MyTask implements Runnable {

    public void run() {
        System.out.println("Runnable thread running");
    }
}

public class Main {
    public static void main(String[] args) {

        MyTask obj = new MyTask();

        Thread t = new Thread(obj);

        t.start();
    }
}