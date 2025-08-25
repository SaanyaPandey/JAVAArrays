/*This code shows you how you have to sort arrays in JAVA. */

import java.util.Scanner;
import java.util.Arrays;

public class SortArray {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    // Input
    System.out.print("Enter size of array: ");
    int n = sc.nextInt();
    int arr[] = new int[n];

    System.out.println("Enter " + n + " elements:");
    for(int i=0; i<n; i++) {
      arr[i] = sc.nextInt();
    }

    // Sorting in ascending order
    Arrays.sort(arr);
    System.out.println("\nArray in Ascending Order:");
    for(int i=0; i<n; i++) {
      System.out.print(arr[i] + " ");
    }

    // Sorting in descending order
    System.out.println("\n\nArray in Descending Order:");
    for(int i=n-1; i>=0; i--) {
      System.out.print(arr[i] + " ");
    }
  }
}
