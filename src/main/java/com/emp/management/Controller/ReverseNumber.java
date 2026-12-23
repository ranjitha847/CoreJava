package com.emp.management.Controller;

public class ReverseNumber {
    public static void main(String args[]) {
        System.out.println("reverse Number : "+ reverseNumber(52563));
        System.out.println("reverse String : "+reverseString("ranjitha"));


    }
    public static int reverseNumber(int num){
        int digit =0,rev=0;
        while(num >0){
            digit = num %10;
            rev = rev * 10 + digit;
            num = num /10;
        }
        return rev;
    }

    public static String reverseString(String str){
        String rev = "";
        for(int i=str.length()-1;i>=0;i--){
            rev= rev+str.charAt(i);
        }
        return rev;
    }
}
