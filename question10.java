import java.util.Scanner;
public class question10 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String correct = "Bjarne Stroustrup";
        int attempts = 0;

        while (attempts < 3) {
            System.out.print("Who is the inventor of C++? ");
            String answer = sc.nextLine();

            if (answer.equalsIgnoreCase(correct)) {
                System.out.println("Good");
                return;
            } else {
                System.out.println("Try again");
            }
            attempts++;
        }

        System.out.println("The correct answer is: " + correct);
        sc.close();
    }
}
