package Programs;

import java.util.*;

public class LargestSubArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        int val = sc.nextInt();
        // largest sub array

        // approach 1 brute force O(n2)
        // int largestSubArray = 0;
        // for(int i=0;i<nums.length;i++){
        // int sum=0;
        // for(int j=i;j<nums.length;j++){
        // sum+=nums[j];
        // if(sum==val) largestSubArray = Math.max(j-i+1, largestSubArray);
        // }
        // }
        // System.out.print(largestSubArray);

        // approach 2 HashMap.. optimal if array contain -ve values
        // HashMap<Integer, Integer> preSum = new HashMap<>();
        // int sum = 0;
        // int largestSubArray = 0;
        // for (int i = 0; i < nums.length; i++) {
        // sum += nums[i];
        // if (sum == val) {
        // largestSubArray = Math.max(i + 1, largestSubArray);
        // }
        // int rem = sum-val;
        // if(preSum.containsKey(rem)){
        // int len = i - preSum.get(rem) ;
        // largestSubArray = Math.max(len, largestSubArray);
        // }// 2 0 0 5 and my val = 5
        // if(!preSum.containsKey(sum)){
        // preSum.put(sum, i);
        // }
        // }
        // System.out.print(largestSubArray);

        // Approach 3 two pointer optimal for positive array values
        int left = 0;
        int right = 0;
        int sum = nums[0];
        int largestSubArray = 0;
        while (right < nums.length) {
            while (sum > val) {
                sum -= nums[left];
                left++;
            }
            if (sum == val) {
                largestSubArray = Math.max(right - left + 1, largestSubArray);
            }
            right++;
            if (right < nums.length)
                sum += nums[right];

        }
        System.out.print(largestSubArray);

    }
}