package com.emp.management.Controller;

public class ArmstrongNumber {
    public static void main(String args[]){
        int num = 125;
        int digit = 0,sum=0, temp= num;
        while(num>0){
            digit = num % 10;
            sum = sum + digit*digit*digit;
            num = num/10;
        }

        if(sum == temp){
            System.out.println("armstrong number");
        }
        else{
            System.out.println("Not an armstring number");
        }
    }
}
