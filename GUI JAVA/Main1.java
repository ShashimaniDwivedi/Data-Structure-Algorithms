
class Polynomial {
    int[] coefficients;

    Polynomial(int... coeff) {
        coefficients = coeff;
    }

    void display() {
        for (int i = 0; i < coefficients.length; i++) {
            if (i > 0 && coefficients[i] > 0)
                System.out.print(" + ");

            if (coefficients[i] < 0)
                System.out.print(" - ");

            System.out.print(Math.abs(coefficients[i]));

            if (i < coefficients.length - 1)
                System.out.print("x^" + (coefficients.length - 1 - i));
        }
    }
}

public class Main1 {
    public static void main(String[] args) {
        Polynomial p = new Polynomial(3, 2, 1);
        p.display();
    }
}
