import java.util.Scanner;

public class question12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base (a): ");
        int a = sc.nextInt();
        
        System.out.print("Enter result (b): ");
        int b = sc.nextInt();

        int x = 0;
        int power = 1;

        while (power < b) { // Calculate a^x until it exceeds b     
            power *= a;
            x++;
        }
        if (power == b)
            System.out.println("Exponent x = " + x);
        else
            System.out.println("No integer exponent found.");
        
        sc.close();
    }
}
