package Programs;
import java.util.*;
public class SingleNum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        // HashMap<Integer,Integer> map = new HashMap<>();

        // for(int i=0;i<nums.length;i++){
        //     map.put(nums[i], map.getOrDefault(nums[i], 0)+1);
        // }//o(n)
        // map.forEach((key,value)->{
        //     if(value==1){
        //         System.out.println(key);
        //         return;
        //     }
        // });//o(n/2)
        // //O(n+n/2)

        int xor=0;
        for(int i=0;i<nums.length;i++){
            xor = xor^nums[i];
        }
        System.out.println(xor);
        
    }
}