public class Prime {
    public static void main(String[] args) {

        int a = 6;
        boolean prime = true;

        for (int i = 2; i < a; i++) {
            if (a % i == 0) {
                prime = false;
                break;
            }
        }

        if (prime)
            System.out.println("Prime no");
        else
            System.out.println("Not prime");
    }
}
