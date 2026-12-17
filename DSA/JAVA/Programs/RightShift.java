package Programs;

import java.util.*;

public class RightShift {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int k = sc.nextInt();
        int swap = k%n;
        reverse(arr, 0, n-swap-1); 
        reverse(arr,n-swap,n-1); 
        reverse(arr, 0, n-1); 


        for (int x : arr) {
            System.out.print(x + " ");
        }

        sc.close();
    }

    public static void reverse(int[] arr,int start,int end){
        //two pointers
        while(start<end){
            int temp  = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }



    // public static void rotate(int[] nums, int k) {
    //     int rotate = k%nums.length;
    //     for (int i = 0; i < rotate; i++) {
    //         rightshift(nums);
    //     }
    // }

    // public static void rightshift(int[] nums) {
    //     int n = nums.length; 
    //     int temp = nums[n - 1];
    //     for (int i = n - 1; i >= 1; i--) {
    //         nums[i] = nums[i - 1];
    //     }
    //     nums[0] = temp;
    // }

}