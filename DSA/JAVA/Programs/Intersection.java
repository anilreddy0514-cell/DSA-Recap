package Programs;

import java.util.Stack;

public class Intersection {
    public static void main(String[] args) {

        int[] arr1 = { 1, 4, 5, 6, 7 };
        int[] arr2 = { 1, 2, 5, 6, 9 };
        Stack<Integer> lst = new Stack<>();
        int i = 0;
        int j = 0;
        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] < arr2[j]) {
                i++;

            } else if (arr1[i] > arr2[j]) {
                j++;
            } else {
                if (lst.size() == 0 || lst.peek() != arr2[j]) {
                    lst.push(arr2[j]);
                }
                i++;
                j++;
            }

        }

        for (int num : lst) {
            System.out.print(num + " ");
        }
    }
}
