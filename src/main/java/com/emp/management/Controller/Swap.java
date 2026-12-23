package com.emp.management.Controller;

public class Swap {
    public static void main(String args[]) {
        swap(10,20);
    }

    public static void swap(int n, int m){
        int temp = 0;
        System.out.println("before Swaping : " +n +" "+ m);
        temp=n;
        n = m;
        m=temp;
        System.out.println("after Swaping : " +n +" "+ m);


    }


}
