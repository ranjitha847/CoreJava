package com.emp.management.Controller;

public class PatternPrograms {
    public static void main(String args[]){
        /*
         *
         **
         ***
         ****
         *****
         */
        for(int i = 1;i<= 5 ;i++){
            for(int j= 1; j<=i;j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        /*
         *
         **
         ***
         ****
         *****
         */
        for(int i = 5;i>0 ;i--){
            for(int j= 1; j<=i;j++) {
                System.out.print(" ");
            }
            for(int k=i;k<=5;k++){
                System.out.print("*");
            }
            System.out.println();
        }


        /*
         *****
         ****
         ***
         **
         *
         */
        for(int i=5 ;i>0;i--) {
            for (int j = 1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }


        /*
         *
         **
         ***
         ****
         *****
         */
        for(int i=5 ;i>0;i--) {
            for (int j = 1; j<=i; j++){
                System.out.print(" ");
            }
            for(int k = i;k<=5;k++){
                System.out.print("*");
            }
            System.out.println();
        }

        /*
        1
        12
        123
        1234
        12345
         */
        for(int i=1 ;i<=5;i++) {
            for (int j = 1; j<=i; j++){
                System.out.print(j);
            }

            System.out.println();
        }

        /*
             *
            ***
           *****
          *******
         *********
         */

        for(int i=1  ;i<=5;i++) {
            for (int j = 1; j<= 5-i; j++){
                System.out.print(" ");
            }
            for(int k= 1 ;k<= 2*i-1;k++){
                System.out.print("*");
            }

            System.out.println();
        }

    }
}
