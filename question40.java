public class question40 {
    public static void main(String[] args) {
        int a = 0, b = 1, c;// Initialize the first two Fibonacci numbers
        System.out.print(a + ", " + b);// Print the first two Fibonacci numbers

        for (int i = 2; i < 9; i++) {// Loop to calculate the next Fibonacci numbers
            c = a + b;  // Calculate the next Fibonacci number
            System.out.print(", " + c);
            a = b;// Update a to the previous b
            b = c;// Update b to the newly calculated Fibonacci number
        }

        System.out.println();   // Print a new line after the sequence
    }
}