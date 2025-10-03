import java.util.Scanner;
public class question17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER STRING : ");
        String str = sc.nextLine();
        
        StringBuilder c = new StringBuilder(); // Using StringBuilder for efficient string manipulation // Strings in Java are immutable — once created, they cannot be changed.
        // StringBuilder allows you to append characters or strings dynamically without creating many intermediate objects.

        for(char ch : str.toCharArray()) {
            if(ch >= 'A' && ch <= 'Z') {
                char mirrored = (char) ('Z' - (ch - 'A')); // Calculate the mirrored character for uppercase letters 
                c.append(mirrored);
            } else if(ch >= 'a' && ch <= 'z') {
                char mirrored = (char) ('z' - (ch - 'a'));  // Calculate the mirrored character for lowercase letters
                c.append(mirrored);
            } else {
                c.append(ch); // Non-alphabetic characters remain unchanged
            }
        }
        System.out.println("MIRRORED STRING : " + c.toString());
        sc.close();
    }
}
