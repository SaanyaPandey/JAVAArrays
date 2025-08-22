/*This code will show you how you have to reverse the array. */

import java.util.Scanner;
public class ReverseArray {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter size of array you wish to have: ");
    int size = sc.nextInt();
    int array[] = new int[size];

    System.out.println("Enter " + size + " Elements:");
    for ( int i = 0; i < size; i++){
      array[i] = sc.nextInt();
    }

    System.out.println("Reversed Array:");
    for ( int i = size - 1; i >= 0; i--){
      System.out.println(array[i] + " ");
    }

    sc.close();
  }
  
}
