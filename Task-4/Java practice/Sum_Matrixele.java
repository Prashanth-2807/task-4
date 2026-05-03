import java.util.Scanner;
public class Sum_Matrixele {
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     int sum =0;
     int r= sc.nextInt();
     int c = sc.nextInt();
     int [][] a= new int[r][c];
     for(int i=0;i<r;i++){
        for(int j=0;j<c;j++){
            a[i][j]= sc.nextInt();
            sum += a[i][j];
        }
     }
     System.out.println("The matrix is : ");
     for(int i=0;i<r;i++){
        for(int j=0;j<c;j++){
            System.out.print(a[i][j]+ " ");
        }
        System.out.println();
     }
     System.out.println("Sum of Matrix elemants= "+sum);
     sc.close();
    }
}
