import java.util.Scanner;
public class question5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of students :  ");
        int n = sc.nextInt();

        int[] marks = new int[n];
        int range1 = 0 , range2 = 0 , range3 = 0, fail = 0;
        // Input marks for each student
        // and count the number of students in each range 
        System.out.println("Enter marks of the students : ");
        for(int i = 0; i < n; i++) {
            marks[i] = sc.nextInt();
            if (marks[i] >= 81) {
                range1++;
            } else if (marks[i] >= 61) {
                range2++;
            } else if (marks[i] >= 41) {
                range3++;
            } else  {
                fail++;
            }
        }
        System.out.println("Number of students in range 81-100 : " + range1);
        System.out.println("Number of students in range 61-80 : " + range2);
        System.out.println("Number of students in range 41-60 : " + range3);
        System.out.println("Number of students failed : " + fail);
        sc.close();
    }
}
