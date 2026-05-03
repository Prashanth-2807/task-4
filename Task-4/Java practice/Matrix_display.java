import java.util.Scanner;
public class Matrix_display {
    public static void main(String[] args){
         Scanner sc = new Scanner(System.in);
         int r = sc.nextInt();
         int c = sc.nextInt();
         int [][] a = new int[r][c];
         System.out.println("Enter element : "); 
         for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                a[i][j] = sc.nextInt();
            }
         }
         System.out.println("Matrix = ");
         for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
         }
         sc.close();
    }
}
