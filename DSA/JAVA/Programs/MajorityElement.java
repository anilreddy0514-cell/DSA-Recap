package Programs;
import java.util.*;
public class  MajorityElement {
    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        // HashMap<Integer,Integer> map = new HashMap<>();
        // int maxNum=0;
        // int key=0;
        // for(int i=0;i<nums.length;i++){
        // map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        // if(maxNum<map.get(nums[i])){
        // maxNum = map.get(nums[i]);
        // key = nums[i];
        // }
        // }
        // System.out.println(key);

        int cnt = 0;
        int ele = 0;
        for (int i = 0; i < nums.length; i++) {
            if (cnt == 0) {
                cnt++;
                ele = nums[i];
            } else if (nums[i] == ele) {
                cnt++;
            } else {
                cnt--;
            }
        }
        int cnt1 = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == ele)
                cnt1++;
        }

        System.out.println(ele);
    }
}
