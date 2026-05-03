import java.util.Scanner;
public class Max_Min {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int[] a = new int[x];
        for (int i = 0; i < x; i++) {
            a[i] = sc.nextInt();
        }
        int max = 0;
        int min = 0;
        for (int n:a) {
            if (n > max) {
                max = n;
            }
            if (n < min) {
                min = n;
            }
        }
        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);
        sc.close();
    }   
}