/*This code shows you how you can find the largest number in the array. */

import java.util.Scanner;
public class LargestInArray {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the elements you wish to have in your array :");
    int size = sc.nextInt();
    int array[] = new int[size];

    System.out.println("Enter " + size + " elements:");
    for(int i = 0; i < size; i++){
      array[i] = sc.nextInt();
    }

    int max = array[0];
    for( int i=1; i < size; i++){
      if( array[i] > max){
        max = array[i];
      }
    }
    System.out.println("Largest Element: " + max);
    sc.close();
  }
  
}
