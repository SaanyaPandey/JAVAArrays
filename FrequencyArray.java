package JAVAArrays;

import java.util.Scanner;
public class FrequencyArray {
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the number of elements you wish to have in your array: ");
    int size = sc.nextInt();
    int arr[] = new int[size];
    int freq[] = new int[size];
    boolean visited[] = new boolean[size]; 

    System.out.println("Enter " + size + " elements: ");
    for(int i = 0; i < size; i++){
      arr[i] = sc.nextInt();
    }

    //count frequency
    for ( int i = 0; i < size; i++){
      if(visited[i] == true)
      continue;

      int count = 1;
      for(int j = i +1; j < size; j++){
        if(arr[i] == arr[j]){
          count++;
          visited[j] = true; //mark as visited
        }
      }
      freq[i] = count;
    }
    System.out.println("\nFrequency of each element: ");
    for(int i = 0; i < size; i++){
      if(visited[i] == false){
        System.out.println(arr[i] + " occurs " + freq[i] + " time(s) ");
        
      }
    }
  }
  
}

