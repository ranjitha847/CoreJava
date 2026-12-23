package com.emp.management.Controller;

public class IntegerSum {
    public static void main(String args[]){
        int num = 23231,digit=0,sum =0;

       while(num>0){
           digit = num%10;
           sum = sum + digit;
           num = num/10;

       }
       System.out.println("Sum : "+sum);
    }
}
