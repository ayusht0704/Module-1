import java.util.Scanner;
public class question2 {
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER PURCHASE AMOUNT : ");
        double purchaseAmount = sc.nextDouble();
        System.out.println("ENTER ITEM CATEGORY (1 for FOOTWEAR, 2 for Clothing) : ");
        int category = sc.nextInt();
        double discount = 0.0;
        switch (category) {
            case 1: // FOOTWEAR
    if (purchaseAmount <= 1000 ) {
        discount = purchaseAmount * 0.05; // 5% discount
    } else if (purchaseAmount >= 1001 && purchaseAmount <= 2000) {
        discount = purchaseAmount * 0.075; // 7.5% discount
    } else if (purchaseAmount >= 2001 && purchaseAmount <= 3000) {
        discount = purchaseAmount * 0.10; // 10% discount
    } else if (purchaseAmount >= 3000) {
        discount = purchaseAmount * 0.15; // 15% discount
    }
    break;
    case 2: // Clothing
    if (purchaseAmount >= 1000 && purchaseAmount <= 2000) {
        discount = purchaseAmount * 0.05; // 5% discount
    } else if (purchaseAmount >= 2000 && purchaseAmount <= 3000) {
        discount = purchaseAmount * 0.075; // 7.5% discount
    } else if (purchaseAmount >= 3000) {
        discount = purchaseAmount * 0.10; // 10% discount
    }
    break;
            default:
                System.out.println("Invalid category selected.");
                return; 
        }
        double finalamount = purchaseAmount - discount;
        System.out.println("NET AMOUNT TO BE PAID : " + finalamount);
        sc.close();
    }
}
