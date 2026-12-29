/* 

public class LCM {
    public static void main(String[] args) {
        int a=12;int b=6;
        int prod=a*b;
        int rem=0;
        while(a!=0){
        rem=b%a;
        b=a;
        a=rem;
        }
        System.out.println("HCF is :"+b);
        System.out.println("LCM is : "+prod/b);
    }
    
}
 */

public class LCM {
    public static void main(String[] args) {

        int a = 8;
        int b = 12;

        int max = Math.max(a, b);

        while (true) {

            if (max % a == 0 && max % b == 0) {
                System.out.println("LCM is : " + max);
                break;
            }

            max++;
        }
    }
}
