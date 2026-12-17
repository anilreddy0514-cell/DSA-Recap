package Programs;

import java.util.*;

public class Demo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        int sum = 0;
        int max = Integer.MIN_VALUE;
        int start = 0;
        int ansStart = 0;
        int ansEnd = 0;
        for (int i = 0; i < nums.length; i++) {
            if (sum == 0)
                start = i;
            sum += nums[i];
            if (sum > max) {
                max = sum;
                ansStart = start;
                ansEnd = i;
            }
            if (sum < 0) {
                sum = 0;
            }
        }
        for (int i = ansStart; i <= ansEnd; i++) {
            System.out.print(nums[i]+" ");
        }
        System.out.println(max);
        sc.close();
    }
}