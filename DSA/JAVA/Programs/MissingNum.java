package Programs;

import java.util.Scanner;

public class MissingNum {
    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        //find missing number
        //approach 1
        // int size = n+1;
        // int expectedSum = (size* (size+1))/2;
        // int sum = 0;
        // for(int i=0;i<n;i++){
        //     sum+=arr[i];
        // }
        // System.out.println(expectedSum-sum);
    

        //approach 2 XOR 1^1 = 0    same ^ same = 0
        int xor1=0;
        int xor2=0;
        for(int i=0;i<n;i++){
            xor1 = xor1^(i+1);
            xor2 = xor2^arr[i];
        }
        xor1 = xor1^(n+1);
        System.out.println(xor1^xor2);
    }
}
