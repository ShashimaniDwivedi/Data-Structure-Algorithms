
public class findlar {
    public static void main(String[] args) {
        int[] arr = { 3, 2, 1, 5, 6, 4 };
        int lar = 0;
        int sec = 0;
        for (int i = 0; i < arr.length; i++) {
            if (lar < arr[i]) {
                sec = lar;
                lar = arr[i];
            }

        }
        System.out.println(lar + " " + sec);
    }
}
