interface A {
    default void show() {
        System.out.println("A");
    }
}

interface B {
    default void show() {
        System.out.println("B");
    }
}

class C implements A, B {
    @Override
    public void show() {
        // this Line will work fine
        // System.out.println("Hello");
        A.super.show();
    }

}

public class Main8 {
    public static void main(String[] args) {
        C c = new C();
        c.show();
    }
}
