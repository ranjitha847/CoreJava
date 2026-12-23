package com.emp.management.Controller;

public class Palindrome {
    public static void main(String args[]) {
        palindromeNumber(12321);
        palindromeString("amma");


    }
    public static void palindromeNumber(int num){
        int digit =0,rev=0, temp =num;
        while(num >0){
            digit = num %10;
            rev = rev * 10 + digit;
            num = num /10;
        }
        if(temp==rev){
            System.out.println("Number Is Palindrome");
        }
        else{
            System.out.println("Number Is not a Palindrome");
        }
    }

    public static void palindromeString(String str){
        String rev = "";
        for(int i=str.length()-1;i>=0;i--){
            rev= rev+str.charAt(i);
        }

        if(str.equalsIgnoreCase(rev)){
            System.out.println("String Is Palindrome");
        }
        else{
            System.out.println("String Is not a Palindrome");
        }
    }
}
