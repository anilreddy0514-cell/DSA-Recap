package Programs;

import java.util.Scanner;

//count ooccurance of element in an array
public class Bubble {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        // bubble sort
        for (int i = n - 1; i < n; i--) {
            boolean  swap = false;
            for (int j = 0; j < i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swap =true;
                }
            }
            if (!swap) {
                break;
            }
        }

        for (int num : arr) {
            System.out.print(num + " ");
        }

        sc.close();
    }

}
