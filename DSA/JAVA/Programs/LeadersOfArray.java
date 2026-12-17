package Programs;

import java.util.*;
public record LeadersOfArray() {
    //right side to selected element in array should 
    // be small in order to consider that element as leader.
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        int max = Integer.MIN_VALUE;
        ArrayList<Integer> leaderArray = new ArrayList<>();
        for(int i=n-1;i>=0;i--){
            if(nums[i]>max){
                leaderArray.add(nums[i]);
                max=nums[i];
            }
        }
        System.out.print(leaderArray);

    }
}
