/*This code shows you how you can find the smallest element in an array. */

import java.util.Scanner;
public class SmallestInArray {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the size of array you wish to have: ");
    int size = sc.nextInt();
    int array[] = new int[size];

    System.out.println("Enter " + size + " Elements:");
    for(int i = 0; i < size; i++){
      array[i] = sc.nextInt();
    }
    int minimum = array[0];
    for(int i = 1; i < n; i++){
      if(array[i] < minimum){
        minimum = array[i];
      }
      System.out.println("Smallest element: " + minimum);
      sc.close();
    }
  }
  
}
