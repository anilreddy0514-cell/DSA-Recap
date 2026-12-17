package Programs;
import java.util.*;

public class TwoSum {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        int val = sc.nextInt();

        //approach 1
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<nums.length;i++){
           int bal = val - nums[i];
           if(map.containsKey(bal)){
                System.out.println(map.get(bal) +" "+ i);
                break;
           }else{
            map.put(nums[i],i);
           }

        }

    // int left=0;
    //   int right = nums.length-1;
    //   Arrays.sort(nums);
    //   System.out.println(Arrays.toString(nums));
    //   int[] arr = new int[2];
    //   while(left<right){
    //     int sum = nums[left]+nums[right];
    //     if(sum==val){
    //         arr[0]=left;
    //         arr[1]=right;
    //         break;
    //     }
    //     if(sum<val) {
    //         left++;
    //     }else{
    //         right--;
    //     }
    //   }
    //   System.out.println(Arrays.toString(arr));


    }
}
