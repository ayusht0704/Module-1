public class question4 {
    public static void main(String[] args) {
        System.out.println("Fahrenheit \t Celsius ");
        for (int f = 0; f <= 100; f += 10) {
            double c = (f - 32) * 1.8;
            System.out.printf("%d \t\t %.2f\n", f, c);
        }
    }
}
