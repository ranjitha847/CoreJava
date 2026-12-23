package com.emp.management.Controller;

public class PrimeNumber {
    public static void main(String args[]){

        if(primeOrNot(11)){
            System.out.println("Prime");
        }
        else{
            System.out.println("Not Prime");
        }
    }
    public static boolean primeOrNot(int num){
        boolean isPrime =true;
        if (num <= 1 )
            isPrime = false;
        else {
            for(int i=2;i<num;i++){
                if(num%i ==0) {
                    isPrime = false;
                    break;
                }
            }
        }
        return isPrime;
    }
}
