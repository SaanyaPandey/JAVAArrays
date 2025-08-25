/*This code will show you how to delete an element from an array. */

import java.util.Scanner;
public class Demo{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
     // Input array
    System.out.print("Enter number of elements you wish to have in your array: ");
    int size = sc.nextInt();
    int array[] = new int[size];

    System.out.println("Enter " + size + " elements:");
    for(int i = 0; i < size; i++) {
      array[i] = sc.nextInt();
    }

    System.out.print("Enter index to delete (0 to " + (size-1) + "): ");
    int index = sc.nextInt();

    if(index < 0 || index >= size) {
    System.out.println("Invalid index!");
    } else {
    // Shift elements to the left in the queue
    for(int i = index; i < size - 1; i++) {
      array[i] = array[i + 1];
    }
    size--;   // reduce size logically

    System.out.println("Array after deletion:");
    for(int i = 0; i < size; i++) {
      System.out.print(array[i]);
    }
    }
  }
}