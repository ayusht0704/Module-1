import java.util.Scanner;
public class question38 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("ENTER X1 AND YI");
        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();

        System.out.println("ENTER X2 AND Y2");
        double x2 = sc.nextDouble();  
        double y2 = sc.nextDouble();

        double distance = Math.sqrt(Math.pow((x2 - x1), 2) + Math.pow((y2 - y1), 2));
        System.out.println("DISTANCE BETWEEN TWO POINTS IS: " + distance);
        sc.close();
    }
}


       