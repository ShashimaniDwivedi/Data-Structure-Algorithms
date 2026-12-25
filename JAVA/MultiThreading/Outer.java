// class Outer {

//     class Inner {
//         void show() {
//             System.out.println("Inner class");
//         }
//     }

//     public static void main(String[] args) {

//         Outer obj = new Outer();

//         Outer.Inner obj2 = obj.new Inner();

//         obj2.show();
//     }
// }

class Outer {

    static int x = 10;

    static class Inner {

        void show() {
            System.out.println(x);
        }
    }

    public static void main(String[] args) {

        Outer.Inner obj = new Outer.Inner();

        obj.show();
    }
}