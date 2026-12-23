package com.emp.management.Controller;

public class LeapYear {
    public static void main(String args[]){
        int year = 2027;

        if(year % 400 ==0){
            System.out.println("Leap year");
        }
        else if( year * 100 == 0){
            System.out.println("Not Leap year");
        }
        else if(year % 4 ==0){
            System.out.println("Leap year");
        }
        else {
            System.out.println("Not Leap year");
        }

    }
}
