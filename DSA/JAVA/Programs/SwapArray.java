package Programs;

import java.util.Scanner;

public class SwapArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[5];
       for(int j=0; j<5; j++){
           arr[j] = sc.nextInt();
       }
       swap(arr,0,arr.length);
       for(int x : arr){
        System.out.print(x+" ");
       }
       sc.close();
    }
    static void swap(int[] arr,int i, int n){

       if(i>=n/2) return;
       int temp = arr[i];
       arr[i]=arr[n-i-1];
       arr[n-i-1]=temp;
       swap(arr,i+1,n);

    }
}
