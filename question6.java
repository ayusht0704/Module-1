import java.util.Scanner;
public class question6
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an interger :  ");
        int n = sc.nextInt();
        int sum = 0;
        while (n != 0) {
            sum += n % 10; // Add the last digit to sum
            n /= 10; // Remove the last digit
        }
        System.out.println("Sum of digits is : " + sum);
        sc.close();
    }
} 