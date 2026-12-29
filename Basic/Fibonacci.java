/* public class Fibonacci {
    public static void main(String[] args) {

        int n = 3;

        int a = 0;
        int b = 1;
        int next = 0;

        if (n == 1) {
            System.out.println("Nth term of Fibonacci is : " + a);
        } 
        else if (n == 2) {
            System.out.println("Nth term of Fibonacci is : " + b);
        } 
        else {
            int i = 3;

            while (i <= n) {
                next = a + b;
                a = b;
                b = next;
                i++;
            }

            System.out.println("Nth term of Fibonacci is : " + next);
        }
    }
}
 */

public class Fibonacci {
    public static void main(String[] args) {

        int n = 10;

        int a = 0;
        int b = 1;
        int next;

        System.out.print(a + " " + b + " ");

        int i = 3;

        while (i <= n) {
            next = a + b;

            System.out.print(next + " ");

            a = b;
            b = next;

            i++;
        }
    }
}
