public class question32 {
    public static void main(String[]args){
        int [][] a = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };

        int [][] b = { 
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };

        int c [][]  = new int[3][3]; // Initialize a new 3x3 matrix to store the sum of a and b
        System.out.println("SUM OF MATRIX OF A and B : ");
        for(int i=0 ;i<3 ; i++){ // Loop through each row
            for(int j=0 ; j<3 ; j++){ // Loop through each column
                c[i][j] = a[i][j] + b[i][j];// Add corresponding elements of a and b
                System.out.print(c[i][j] + " ");
            }
            System.out.println();
        }
    }
}
