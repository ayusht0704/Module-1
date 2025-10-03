import java.util.Scanner;

public class question3 {
    public static void main(String[] args) {
        int[][] temp = new int[7][10]; // 7 days, 10 cities
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter max temperatures for 7 days and 10 cities:");
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 10; j++) {
                temp[i][j] = sc.nextInt();
            }
        }

        int maxTemp = temp[0][0], day = 1, city = 1;

        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 10; j++) {
                if (temp[i][j] > maxTemp) {
                    maxTemp = temp[i][j];
                    day = i + 1;
                    city = j + 1;
                }
            }
        }

        System.out.printf("Highest temperature is %d on Day %d in City %d\n", maxTemp, day, city);
        sc.close();
    }
}

