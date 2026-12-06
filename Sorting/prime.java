
import java.util.Arrays;

public class prime {
    public static void sieve(int n) {

        boolean[] isPrime = new boolean[n + 1];

        // Initially assume every number is prime
        Arrays.fill(isPrime, true);

        // 0 and 1 are not prime
        isPrime[0] = false;
        isPrime[1] = false;

        for (int i = 2; i * i <= n; i++) {

            if (isPrime[i]) {

                // Mark multiples of i as non-prime
                for (int j = i * i; j <= n; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        // Print all prime numbers
        for (int i = 2; i <= n; i++) {
            if (isPrime[i]) {
                System.out.print(i + " ");
            }
        }
    }

    public static void main(String[] args) {
        sieve(30);
    }
}
