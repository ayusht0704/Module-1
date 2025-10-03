import java.util.Scanner;
public class question1 {
    public static void main(String a[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER MARKS FOR MATHS : ");
        int math = sc.nextInt();
        System.out.println("ENTER MARKS FOR PHY : ");
        int phy = sc.nextInt();
        System.out.println("ENTER MARKS FOR CHEM : ");
        int chem = sc.nextInt();
        

        if( ( math >= 60 && phy >= 50 && chem >= 40) || (math + phy>=150))
        {
            System.out.println("-------ELIGIBLE FOR ADMISSION -------");
        }
        else{
            System.out.println("-------SORRY!.... NOT ELIGIBLE FOR ADMISSION--------");
        }
        sc.close();
    }
}
