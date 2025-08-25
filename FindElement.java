/*This code will help you to find an element in the array. */

import java.util.Scanner;
public class FindElement {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);

    //Make an Array
    System.out.print("Enter number of elements you wish to have in your array: ");
    int size = sc.nextInt();
    int array[] = new int[size];

    System.out.println("Enter " + size + " elements:");
    for(int i = 0; i < size; i++) {
      array[i] = sc.nextInt();
    }

    //Finding the element
    System.out.print("Write the element you wish to find in your array: ");
    int key = sc.nextInt();

    boolean found = false;
    for(int i = 0; i < size; i++) {
      if(array[i] == key) {
        found = true;
        break;
      }
    }

    if(found) {
      System.out.println("Element FOUND");
    } else {
      System.out.println("Element not FOUND");
    }

  }
}
