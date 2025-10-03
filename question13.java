import java.util.Scanner;
public class question13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);   
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int temp = num;
        int count = String.valueOf(num).length();
        int sum = 0;

        for (int i = count; i >= 1; i--) {
            int digit = temp % 10;
            sum += Math.pow(digit, i);
            temp /= 10;
        }
        if(sum == num) {
            System.out.println(num + " is an Disarium number.");
        } else {
            System.out.println(num + " is not an Disarium number.");
        }
        sc.close();
    }
}

/*DISARIUM = 
 * A Disarium number is a number where the sum of its digits raised to the power of their respective positions equals the number itself.
 * For example, 89 is a Disarium number because 8^1 + 9^2 = 8 + 81 = 89.
 * 
 * AMSTRONG =
 * An Armstrong number is a number that is equal to the sum of its own digits each raised to the power of the number of digits.
 * For example, 153 is an Armstrong number because 1^3 + 5^3 + 3^3 = 1 + 125 + 27 = 153.
 */


/* import java.util.Scanner;

public class ArmstrongCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int num = sc.nextInt();
        int temp = num;
        int digits = String.valueOf(num).length();
        int sum = 0;

        while (temp > 0) {
            int digit = temp % 10;
            sum += Math.pow(digit, digits);
            temp /= 10;
        }

        if (sum == num)
            System.out.println(num + " is an Armstrong number.");
        else
            System.out.println(num + " is NOT an Armstrong number.");

        sc.close();
    }
}
 */