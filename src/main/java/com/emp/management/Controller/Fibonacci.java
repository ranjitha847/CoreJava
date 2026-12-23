package com.emp.management.Controller;

public class Fibonacci {
    public static void main(String args[]){
       int first =0,second=1;
       int n=10;

       for(int i=0;i<=n;i++){
           System.out.print(fib(i) + " ");
       }
    }
    public static int fib(int n){

        if(n<=1){
            return n;
        }
        else{
            return fib(n-1)+ fib(n-2);
        }
    }
}
