package Basics_of_java;

import java.util.Scanner;

//======================================================================================================================
// Q.1.find the largest of the 3 numbers
//----------------------------------------------------------------------------------------------------------------------
//public class C_conditionals_loops {
//    static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Enter the value of a");
//        int a = input.nextInt();
//        System.out.println("Enter the value of b");
//        int b = input.nextInt();
//        System.out.println("Enter the value of c");
//        int c = input.nextInt();
//        int max = a;
//        if (b>max) {
//            max = b;
//        } else if (c>max){
//            max = c;
//        }
//        System.out.println(max);
//    }
//}

//======================================================================================================================
// Q.2. Alphabet case check for the sentence, word, letter.
//----------------------------------------------------------------------------------------------------------------------
//public class C_conditionals_loops {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Enter your word or sentence");
//        String word = input.nextLine();
//        boolean uppercase = false;
//        boolean lowercase = false;
//        for (int i = 0; i < word.length(); i++) {
//            char ch = word.charAt(i);
//            if (ch >= 'a' && ch <= 'z') {
//                lowercase = true;
//            } else if (ch >= 'A' && ch <= 'Z') {
//                uppercase = true;
//            }
//        }
//        if (uppercase && lowercase) {
//            System.out.println("It is a mix");
//        } else if (lowercase) {
//            System.out.println("It is in lowercase");
//        } else if (uppercase) {
//            System.out.println("It is in uppercase");
//        }
//    }
//}

//======================================================================================================================
// Q.3. Count the number of occurrences of a digit in a given number.
//----------------------------------------------------------------------------------------------------------------------
//public class C_conditionals_loops {
//    static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Enter your number");
//        long num = input.nextLong();
//        int count = 0;
//        while (num>0){
//            long rem = num%10;
//            if(rem == 3){
//                count++;
//            }
//            num = num/10;
//        }
//        System.out.println(count);
//    }
//}

//======================================================================================================================
// Q.4. Reverse a number.
//----------------------------------------------------------------------------------------------------------------------
public class C_conditionals_loops {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your number");
        int num = input.nextInt();
        int reverse = 0;
        while (num > 0) {
            int rem = num % 10;
            reverse = reverse * 10 + rem;
            num = num / 10;
        }
        System.out.println(reverse);
    }
}