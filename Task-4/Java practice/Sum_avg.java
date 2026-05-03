import java.util.Scanner;
public class Sum_avg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum=0;
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            sum += a[i];
        }
        double avg =sum/n;
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + avg);
        sc.close();
    }   
}