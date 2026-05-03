import java.util.Scanner;
public class Secondlarg_smal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int[] y = new int[x];
        for (int i = 0; i < x; i++) {
            y[i] = sc.nextInt();
        }
        for(int i=1;i<x;i++){
            for(int j=0;j<x-i;j++){
                if(y[j]>y[j+1]){
                    int temp=y[j];
                    y[j]=y[j+1];
                    y[j+1]=temp;
                }
            }
        }
        System.out.println("Second largest: " + y[x-2]);
        System.out.println("Second Smallest: " + y[1]);
    }   
}