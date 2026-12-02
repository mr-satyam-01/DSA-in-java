package Basics_of_java;

import java.util.Scanner;
//------------------------------------------------------------------------------------------------------------------------
//Q1. Define two methods to print the maximum and the minimum number respectively among three numbers entered by the user.
//------------------------------------------------------------------------------------------------------------------------

public class E_methods {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number");
        int num1 = sc.nextInt();
        System.out.println("Enter second number");
        int num2 = sc.nextInt();
        System.out.println("Enter third number");
        int num3 = sc.nextInt();
        int max = maximum(num1, num2, num3);
        System.out.println("Your maximum number is: " + max);

        int min = minimum(num1, num2, num3);
        System.out.println("Your minimum number is: " + min);
    }
  static  int  maximum(int num1, int num2, int num3) {
        if(num1 > num2 && num1 > num3){
            return num1;
        } else if(num2 > num1 && num2 > num3){
            return num2;
      } else if(num3 > num1 && num3 > num2){
            return num3;
      }
      return num1; // fallback if numbers are equal
  }

    static  int  minimum(int num1, int num2, int num3) {
        if(num1 < num2 && num1 < num3){
            return num1;
        } else if(num2 < num1 && num2 < num3){
            return num2;
        } else if(num3 < num1 && num3 < num2){
            return num3;
        }
        return num1; // fallback if numbers are equal
    }

}

//------------------------------------------------------------------------------------------------------------------------
// the optimised version of the above code
//------------------------------------------------------------------------------------------------------------------------

//public class E_methods {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter three numbers: ");
//        int num1 = sc.nextInt();
//        int num2 = sc.nextInt();
//        int num3 = sc.nextInt();
//        System.out.println("maximum: " + maximum(num1, num2, num3));
//        System.out.println("minimum: " + minimum(num1, num2, num3));
//        sc.close();
//    }
//    static int maximum(int num1, int num2, int num3){
//      return Math.max(num1, Math.max(num2, num3));
//    }
//    static int minimum(int num1, int num2, int num3){
//        return Math.min(num1, Math.min(num2, num3));
//    }
//}