import java.util.Scanner;
public class Count_Occurence {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int count = 0;
        int z = sc.nextInt();
        int[] x = new int[z];
        for (int i = 0; i < z; i++) {
            x[i] = sc.nextInt();
        }
        int t = sc.nextInt();
        for (int i=0; i<z; i++) {
            if (x[i] == t) {
                count++;
            }
        }
        System.out.println("Count = "+count);
        sc.close();
    }   
}