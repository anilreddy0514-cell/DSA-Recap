package Programs;

import java.util.Scanner;

public class Fibanacci {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(fab(n));;
       sc.close();
    }
    static int fab(int n){
        if(n<=1) return n;
        int last = fab(n-1);
        int slast = fab(n-2);
        return last+slast;
    }
}