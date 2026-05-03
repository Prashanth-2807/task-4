import java.util.Scanner;
public class Reverse_array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int z = sc.nextInt();
        int[] x = new int[z];
        for (int i = 0; i < z; i++) {
            x[i] = sc.nextInt();
        }
        for (int i=z-1; i>=0; i--) {
            System.out.print(x[i]+" ");
        }
        sc.close();
    }   
}