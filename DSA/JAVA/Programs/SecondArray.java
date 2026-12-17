package Programs;
import java.util.*;
public class SecondArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        
        int secondSmallest = ssmallest(arr);
        int secondlargest = slargest(arr);

        System.out.println("2nd smallest : " + secondSmallest + " and 2nd largest : " + secondlargest);

        sc.close();
    }

    private static int slargest(int[] arr) {
        int largest = arr[0];
        int slargest = Integer.MIN_VALUE; 
        
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > largest) {
                slargest = largest;
                largest = arr[i];
            } else if (arr[i] < largest && arr[i] > slargest) {
                slargest = arr[i];
            }
        }
        return slargest;
    }

    private static int ssmallest(int[] arr) {
        int smallest = arr[0];
        int ssmallest = Integer.MAX_VALUE;
        
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < smallest) {
                ssmallest = smallest;
                smallest = arr[i];
            } else if (arr[i] > smallest && arr[i] < ssmallest) {
                ssmallest = arr[i];
            }
        }
        
        return ssmallest; 
    }
}