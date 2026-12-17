
class Main3 {

    static void methodC() {

        System.out.println("Inside methodC");
        throw new ArithmeticException("Division by zero");
    }

    static void methodB() {
        System.out.println("Inside methodB");
        methodC();
    }

    static void methodA() {
        try {
            System.out.println("Inside methodA");
            methodB();
        } catch (ArithmeticException e) {
            System.out.println("Exception caught in methodA");
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {
        methodA();
    }
}
