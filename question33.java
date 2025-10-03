import java.util.Scanner;
public class question33 {
    public static void main(String[] args) {
        System.out.println("Enter a string:");
        Scanner sc = new Scanner(System.in);
        
        String str = sc.nextLine();
        int vowels = 0;
        int consonants = 0;
        
        str = str.toLowerCase(); // Convert to lowercase for easier comparison

        for(int i =0 ; i < str.length() ; i++){ // Loop through each character in the string
            char ch =str.charAt(i);// Get the character at index i 

            if(ch>='a' && ch>='z'){ // Check if the character is a letter
                // Check if the character is a vowel
                if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                    vowels++;
                } else {
                    consonants++;
                }
            }

        }
    }
}

