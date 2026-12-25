class A{
public void color(
){
    System.out.println("Color");
}
}
class B extends A{
    public void show(){
        super.color();
        System.out.println("B method");
    }
}
public class new {
    public static void main(String[] args){
        B obj=new B();
        b.show();
    }
    
}
