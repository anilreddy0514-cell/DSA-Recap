package Programs;

import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
    
       if(check(str,0,str.length())){
        System.out.println("Its a palindrome");
       }else{
        System.out.println("Its not a palindrome");
       }
       sc.close();
    }
    static boolean check(String str,int i,int n){
        if(i>=n/2) return true;
        if(str.charAt(i)!=str.charAt(n-i-1)){
            return false;
        }
        return check(str, i+1, n);
    }
}
