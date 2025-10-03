import java.util.Scanner;

public class question11 {
    public static void main(String[] args) {
        
        System.out.print("Enter a single digit number: ");
        int n = 5;

        int nn = n * 10 + n;        
        int nnn = n * 100 + nn;     

        int sum = n + nn + nnn;
        System.out.println(n + " + " + nn + " + " + nnn + " = " + sum);
        
    }
}
