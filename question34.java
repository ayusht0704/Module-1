import java.util.Scanner;
public class question34 {
    public  static void main(String[]args){
        Scanner sc =new Scanner (System.in);
        System.out.println("ENTER 1st NUMBER");
        int a = sc.nextInt();

        System.out.println("ENTER 2nd NUMBER");
        int b = sc.nextInt();

        System.out.println("ENTER THE OPERATION \n 1.ADD \n 2.SUB \n 3.MULTI \n 4.DIV : ");
        int op = sc.nextInt();

        switch (op) {
            case 1:
                System.out.println("SUM =  "+(a+b));
                break;
            case 2:
                System.out.println("SUBTRACTION =  "+(a-b));
                break;
            case 3:
                System.out.println("MULTIPLICATION =  "+(a*b));
                break;
            case 4:
                System.out.println("DIVISION =  "+(a/b));
                break;
            default:
                System.out.println("INVALID OPERATION");
                break;
        }
    }
}