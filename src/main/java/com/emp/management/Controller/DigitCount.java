package com.emp.management.Controller;

public class DigitCount {
    public static void main(String args[]){
        int num = 321456987;
        int count =0;
        while(num>0){
            num = num /10;
            count++;
        }
        System.out.println(count);
    }
}
