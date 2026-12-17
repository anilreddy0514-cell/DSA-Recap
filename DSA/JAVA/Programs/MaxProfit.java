package Programs;
import java.util.*;
public class MaxProfit {
    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        int sum = 0;
        int currentNum = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < currentNum) {
                currentNum = nums[i];
            }
            if (nums[i] - currentNum > sum) {
                sum = nums[i] - currentNum;
            }

        }
        System.out.println(sum);
    }
}