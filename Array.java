import java.util.Scanner;

class Main {
  public static void main(String[] args) {

     Scanner sc = new Scanner(System.in);
     
     System.out.print("Enter the number of elements in the array: ");
     int n = sc.nextInt();
     
     int arr[] = new int[n];

    int max = Integer.MIN_VALUE;
    int min Integer.MAX_VALUE;
    
    System.out.println("Enter the " + n + " elements of the array:");
    
    for (int i = 0; i < n; i++){
        arr[i] = sc.nextInt();
        
        if (arr[i] > max){
            max = arr[i];
        }
        
        if (arr[i] < min){
            min = arr[i];
        }
    }
    
    System.out.println("Array elements are:");
    for (int i =0; i < n; i++){
        System.out.println(arr[i]);
    }
    
    int span = max - min;
    
    System.out.println("Maximum = " + max);
    System.out.println("Minimum = " + min);
    System.out.println("Span of array = " + span);
