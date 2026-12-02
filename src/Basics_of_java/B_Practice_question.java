package Basics_of_java;

import java.util.Scanner;

//======================================================================================================================
// Q1.Write a program to print whether a number is even or odd, also take input from the user.
//----------------------------------------------------------------------------------------------------------------------
//public class Practice_question {
//    static void main() {
//        Scanner input = new Scanner(System.in);
//        int number = input.nextInt();
//        if (number % 2 == 0) {
//            System.out.println("The number is even");
//        } else {
//            System.out.println("The number is odd");
//        }
//    }
//}

//======================================================================================================================
// Q2.Take name as input and print a greeting message for that particular name.
//----------------------------------------------------------------------------------------------------------------------
//public class Practice_question {
//    static void main(String[] args) {
//        System.out.println("what is your name");
//        Scanner input = new Scanner(System.in);
//        String name = input.next();
//        System.out.println("hello " + name);
//    }
//}

//======================================================================================================================
// Q3. Write a program to input principal, time, and rate (P, T, R) from the user and find Simple Interest.
//----------------------------------------------------------------------------------------------------------------------
//public class Practice_question {
//    static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Enter the principal ");
//        int principal = input.nextInt();
//        System.out.println("Enter the time ");
//        int time = input.nextInt();
//        System.out.println("Enter the rate ");
//        int rate = input.nextInt();
//        System.out.println("your simple interest is ");
//        System.out.println((principal * time * rate) / 100);
//    }
//}

//======================================================================================================================
// Q4. Take in two numbers and an operator (+, -, *, /) and calculate the value. (Use if conditions)
//----------------------------------------------------------------------------------------------------------------------
//public class Practice_question {
//    static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Enter your first number ");
//        int num1 = input.nextInt();
//        System.out.println("Enter your second number ");
//        int num2 = input.nextInt();
//        if(num1 >= num2){
//            System.out.println(num1 - num2);
//        }else{
//            System.out.println(num2 - num1);
//        }
//    }
//}

//======================================================================================================================
// Q.5 To calculate Fibonacci Series up to n numbers.
//----------------------------------------------------------------------------------------------------------------------
//public class Practice_question {
//    static void main(String[] args) {
//      int n = 10;
//       int a = 0;
//        int b = 1;
//        System.out.println(a);
//        System.out.println(b);
//       for(int i = 0; i < n; i++){
//           System.out.println( a + b);
//
//           int  next = a + b;
//           a = b;
//            b = next;
//       }
//    }
//}

//======================================================================================================================
// Q.6. To find out whether the given String is Palindrome or not.
//----------------------------------------------------------------------------------------------------------------------
/* { pallindrome refers to if we reverse the letter of a word and it makes same word again then it is palidrome like
namam = naman } */
//----------------------------------------------------------------------------------------------------------------------
//public class Practice_question {
//    static void main(String[] args) {
//        System.out.println("Enter your string: ");
//        Scanner input = new Scanner(System.in);
//        String word = input.next();
//        String reverse = "";
//        for (int i = word.length() - 1; i >= 0; i--) {
//            reverse = reverse + word.charAt(i);
//        }
//        if (word.equals(reverse)) {
//            System.out.println("The string is pallindrome");
//        } else {
//            System.out.println("The string is not pallindrome");
//        }
//    }
//}

//======================================================================================================================
// Q.7. To find Armstrong Number between two given number.
//----------------------------------------------------------------------------------------------------------------------
//armstrong number means if there is one num {i = 153} so there are 3 digit now { armstrong = 1 ^3 + 5^3 + 3^3 = 153 } means it
// is same as the "i" so it is a armstrong number
//----------------------------------------------------------------------------------------------------------------------
public class B_Practice_question {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter start number: ");
        int num1 = input.nextInt();
        System.out.println("Enter end number: ");
        int num2 = input.nextInt();
        for(int i = num1; i <= num2; i++){
            int length = String.valueOf(i).length();
            int first = (i/100);
            int second = ((i/10)%10);
            int third = (i%10);
            double armstrong = Math.pow(first, length) + Math.pow(second, length) + Math.pow(third, length);

            if(armstrong == i){
                System.out.println(i);
            }
        }
    }
}
