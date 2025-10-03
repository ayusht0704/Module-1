class MatrixPrinter {
    int n;

    // Constructor
    MatrixPrinter(int n) {
        this.n = n;
    }
    // Static method to print the matrix
    static void printMatrix(MatrixPrinter mp) {
        for (int i = 0; i < mp.n; i++) {
            for (int j = 0; j < mp.n; j++) {
                System.out.print(mp.n + " ");
            }
            System.out.println();
        }
    }
    // Display method
    void display() {
        System.out.println("Matrix of size " + n + "x" + n + " with all elements as " + n + ":");
        MatrixPrinter.printMatrix(this);
    }
}
public class question15 {
    public static void main(String[] args) {
        MatrixPrinter mp = new MatrixPrinter(3);
                mp.display();
        }
}