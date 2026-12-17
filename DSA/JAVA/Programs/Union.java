package Programs;

import java.util.Stack;
import java.util.TreeSet;

public class Union {
    public static void main(String[] args) {

        int[] arr1 = { 1, 4, 5, 6, 7 };
        int[] arr2 = { 1, 2, 5, 6, 9 };
        Stack<Integer> lst = new Stack<>();
        int i = 0;
        int j = 0;
        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] <= arr2[j]) {
                if (lst.size() == 0 || lst.peek() != arr1[i]) {
                    lst.push(arr1[i]);

                }
                i++;
            } else {
                if (lst.size() == 0 || lst.peek() != arr2[j]) {
                    lst.push(arr2[j]);

                }
                j++;
            }

        }
        while (i < arr1.length) {
            lst.push(arr1[i]);
            i++;
        }
        while (j < arr2.length) {
            lst.push(arr2[j]);
            j++;
        }

        for (int num : lst) {
            System.out.print(num + " ");
        }
        // int[] arr1= {1,4,5,6,7};
        // int[] arr2={1,2,5,6,9};

        // TreeSet<Integer> lst = new TreeSet<>();
        // for(int i=0;i<arr1.length;i++){
        // lst.add(arr1[i]);
        // }

        // for(int j=0;j<arr2.length;j++){
        // lst.add(arr2[j]);
        // }

        // for(int num:lst){
        // System.out.print(num+" ");
        // }
    }
}
