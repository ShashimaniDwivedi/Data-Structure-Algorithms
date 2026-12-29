

public class HCF {
    public static void main(String[] args) {
        int a=6;int b=9;
        int rem=0;
        while(a!=0){
        rem=b%a;
        b=a;
        a=rem;
        }
        System.out.println(b);
    }
    
}
