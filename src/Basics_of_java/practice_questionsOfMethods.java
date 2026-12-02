package Basics_of_java;

import java.util.Scanner;
//----------------------------------------------------------------------------------------------------------------------
//Q1. Define a program to find out whether a given number is even or odd.
//----------------------------------------------------------------------------------------------------------------------

public class practice_questionsOfMethods {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.println("Enter your integer");
        int a = sc.nextInt();
        OddEven(a);
    }

    static void OddEven(int a){
        if(a % 2 == 0){
            System.out.println("Even");
        }else{
            System.out.println("Odd");
        }
    }
}
