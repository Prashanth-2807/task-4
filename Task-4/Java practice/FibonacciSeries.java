import java.util.Scanner;
public class FibonacciSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of terms (n): ");
        int n = sc.nextInt();
        int a = 0, b = 1;
        System.out.println("The Fibonacci series up to " + n + " is:");
        for (int i = 1; i <= n; i++) {
            int next = a + b;
            a = b;
            b = next;
            System.out.print(a + " ");
        }
        sc.close();
    }

}