class addNum {
    public static void sum(int a, int b) {
        while (b != 0) {
            int carry = (a & b) << 1;
            a = a ^ b;
            b = carry;
        }
        System.out.println(a);
    }

    public static void sub(int a, int b) {
        while (b != 0) {
            int borrow = (~a & b) << 1;
            a = a ^ b;
            b = borrow;
        }
        System.out.println(a);
    }

    public static void main(String[] args) {
        int a = 3;
        int b = 4;
        sum(a, b);
        sub(a, b);

    }
}