package Programs;
import java.util.*;
public class ZerosToEnd {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int j = -1;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]==0){
                j=i;
                break;
            }
        }
        for(int i=j+1;i<arr.length;i++){
            if(arr[i]!=0){
                swap(arr, i, j);
                j++;
            }   
        }
        //        i  
        // 1 0 0 3 0 6 8
        //   j

        //.       i     
        // 1 3 0 0 6 8
        //     j      


        // int count = 0;
        // ArrayList<Integer> units = new ArrayList<>();
        // for(int x:arr){
        // if(x==0){
        // count++;
        // }else{
        // units.add(x);
        // }
        // }
        // for(int i=0;i<arr.length;i++){
        // if(i<arr.length-count){
        // arr[i]=units.get(i);
        // }else{
        // arr[i]=0;
        // }
        // }

        for (int x : arr) {
            System.out.print(x + " ");
        }

        sc.close();
    }

    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

}