import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

public class Duplicate {
   public static void main(String args[]){
       int[] arr = {22,11,5,11,5,7};
//       LinkedHashSet<Integer> set = new LinkedHashSet<>();
//       for(int ele :arr){
//           set.add(ele);
//       }
//
//       int[] unique = new int[set.size()];
//       int count=0;
//       for(int ele:set){
//           unique[count]=ele;
//           count++;
//       }
//       System.out.println(Arrays.toString(unique));
       LinkedHashMap<Integer,Integer> lst = new LinkedHashMap<>();
       for(int val:arr){
           lst.put(val,lst.getOrDefault(val,0)+1);
       }
       lst.forEach((key,value) -> System.out.println(key));
   }

}
j