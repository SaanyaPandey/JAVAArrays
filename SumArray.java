/*This code shows you how to do the sum of an array elements. */

import java.util.Scanner;
public class SumArray {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the number of elements: ");
    int size = sc.nextInt();
    int array[] = new int[size];

    System.out.println("Enter " + size + " elements:");
    for ( int i = 0; i < size; i++){
      array[i] = sc.nextInt();
    }

    int sum = 0;
    for ( int i = 0; i < size; i++){
      sum = sum + array[i];
    }

    System.out.println("Sum of Array = "+ sum);
    sc.close();
  }
  
}
