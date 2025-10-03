import java.util.Scanner;
public class question9 { 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the text:");
        String text = sc.nextLine().toLowerCase();
        System.out.print("Enter the word to count: ");
        String word = sc.nextLine().toLowerCase();

        String[] words = text.split("\\s+"); //Splits the entire input text into an array of words, using one or more whitespace characters as the delimiter.
        int count = 0;

        for (String w : words) { //Starts an enhanced for loop to go through each word w in the words array.
            if (w.equals(word)) count++; //If the current word w is equal to the specified word, it increments the count.
            // The equals method is used to compare the content of the strings, ensuring case-insensitive comparison since both text and word are converted to lowercase.
            // This ensures that the comparison is not affected by case differences, making the word count accurate regardless of how the user inputs the word (e.g., "Word", "word", or "WORD" will all be counted as the same word).    
        }

        System.out.println("Occurrences of \"" + word + "\": " + count);
        sc.close();
    }
}
    

