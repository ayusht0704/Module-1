import java .util.Scanner;
public class question14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER A NUMBER: ");
        int num = sc.nextInt();
        int sum = 0;
        int temp = num;

        while(temp !=0){
            sum += temp%10;
            temp /=10;
        }
        if(sum % 2 == 0){
            System.out.println(num + " -> SUM OF THE NUMBER IS EVENISH");
        } else {
            System.out.println(num + " -> SUM OF THE NUMBER IS ODDISH");
        }
    }
}
