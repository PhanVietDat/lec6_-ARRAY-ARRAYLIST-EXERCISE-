package lec6_exercise;
import java.util.Scanner;
public class ex3_CountOccurrences {
    public static void main (String [] args) {
        Scanner scanner = new Scanner (System.in);
        System.out.println("Enter the number of elements of the array :");
        int n = scanner.nextInt();
        int number[] = new int[n];
        System.out.println("Enter the elements :");
        for(int i=0; i<n; i++) {
            number[i] = scanner.nextInt();
        }
        System.out.println("Enter X :");
        int x = scanner.nextInt();
        int count = 0;
        for (int num : number) {
            if (num == x) {
                count++;
            }
        }
        System.out.println("The number " + x + " appears " + count + " times.");
    }
    
}
