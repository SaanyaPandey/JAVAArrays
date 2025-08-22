/*This code helps you to print the elements of the array. */


import java.util.Scanner;
public class ArrayPrint{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the number of memory locations you want to store your array: ");
    int size = sc.nextInt();

    int arr[] = new int[size];
    System.out.println("Enter " + size + " elements:");

    for (int i = 0; i < size; i++){
      arr[i] = sc.nextInt();
    }

    System.out.println("Array elements are:");
    for ( int i = 0; i < size; i++){
      System.out.print(arr[i] + " ");
    }
    sc.close();
  }
}