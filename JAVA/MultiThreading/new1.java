class A1 {
    public void color() {
        System.out.println("Color");
    }
}

class B1 extends A1 {
    public void show() {
        super.color();
        System.out.println("B method");
    }
}

public class new1 {
    public static void main(String[] args) {
        B1 obj = new B1();
        obj.show();
    }

}
