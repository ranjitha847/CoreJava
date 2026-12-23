package com.emp.management.Controller;

public class CheckPositiveNumber {
    public static void main(String args[]){
        int n=6;

        if(n < 0){
            System.out.println("Number is negative");
        }
        else if(n==0){
            System.out.println("Number is Zero");
        }
        else{
            System.out.println("Number is Positive");
        }
    }
}
