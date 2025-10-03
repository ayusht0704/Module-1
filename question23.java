import java.util.Scanner;
public class question23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER A STRING :");
        String str = sc.nextLine();
        int letters = 0, digits = 0, special = 0, spaces = 0;

        for(int i= 0; i < str.length(); i++){
            char ch = str.charAt(i); //  gives you the character at position i in the string.
            if(Character.isLetter(ch)) { // Check if the character is a letter
                letters++;
            } else if(Character.isDigit(ch)) {// Check if the character is a digit
                digits++;
            } else if(Character.isWhitespace(ch)) {// Check if the character is a whitespace
                spaces++;
            } else {// Check if the character is a special character
                special++;
            }
        }
        System.out.println("LETTERS : " + letters);
        System.out.println("DIGITS : " + digits);   
        System.out.println("SPECIAL CHARACTERS : " + special);
        System.out.println("SPACES : " + spaces);
        sc.close();
    }
}
