package lec6_exercise;
import java.util.Scanner;
import java.util.ArrayList;
public class ex5_FilterEvenNumbers {
     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = scanner.nextInt();
        int[] numbers = new int[n];
        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            numbers[i] = scanner.nextInt();
        }
        ArrayList<Integer> evenList = new ArrayList<>();
        for (int number : numbers) {
            if (number % 2 == 0) {
                evenList.add(number);
            }
        }
        System.out.println("Even numbers (ArrayList): " + evenList); 
}
}
