public class question31 {
    public static void main(String[] args) {
       int arr[] = {3,5,7,9,2,6};
       System.out.println("ARRAY IN REVERSE ORDER: ");
       for(int i = arr.length - 1 ; i >= 0 ; i--){ // Looping from last index to first
          // Printing each element in reverse order
        System.out.print(arr[i]+" ");
       } 
    }
}
