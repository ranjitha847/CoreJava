package com.emp.management.Controller;

public class PowOfANumber {
    public static void main(String args[]){
        int base= 2,pow=5,res =1;
        for(int i=1;i<=5;i++){
            res =res * base;
        }
        System.out.println(res);
    }
}
