package Programs;


import java.util.*;
public class LinearSearch {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int k = sc.nextInt();

        for(int i=0;i<n;i++){
            if(arr[i]==k){
                System.out.println(k +" found at index : "+i);
                return;
            }
        }
    System.out.println(k +" does not exsist");



    }
}