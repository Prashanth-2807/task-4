import java.util.Scanner;
public class SI_Calculator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Principal Amount: ");
        float p = sc.nextFloat();
        System.out.print("Enter Rate of intrest: ");
        float r = sc.nextFloat();
        System.out.print("Engter time in years: ");
        float t = sc.nextFloat();
        float si = (p*r*t)/100;
        System.out.println("Simple interest: " + si);
        sc.close();
    }
}