package Basics_of_java;

import java.util.Scanner;

//======================================================================================================================
// Switch case implementation and also included infinite input & output until stopped
//----------------------------------------------------------------------------------------------------------------------
//public class switch_case {
//    static void main(String[] args) {
//        while (true) {
//            Scanner input = new Scanner(System.in);
//            System.out.println("Enter the name of the fruit");
//            String fruit = input.next();
//            switch (fruit) {
//                case "apple" -> System.out.println("The red fruit");
//                case "banana" -> System.out.println("The yellow fruit");
//                case "orange" -> System.out.println("The orange fruit");
//                case "blueberry" -> System.out.println("The blue fruit");
//                case "guava" -> System.out.println("The green fruit");
//                default -> System.out.println("Didn't identified the fruit");
//            }
//            if (fruit.equals("stop")) {
//                break;
//            }
//        }
//    }
//}

//======================================================================================================================
// Nested Switch case implementation
//----------------------------------------------------------------------------------------------------------------------
public class D_switch_case {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your major subject");
        String Major_subject = input.next();
        System.out.println("Enter your sub major subject");
        String Sub_major_subject = input.next();
        switch (Major_subject) {
            case "Science" -> {
                System.out.println("Hello from science");
                switch (Sub_major_subject) {
                    case "physics" -> System.out.print("Hello from physics");
                    case "chemistry" -> System.out.print("Hello from chemistry");
                    case "biology" -> System.out.print("Hello from biology");
                }
            }
            case "Social science" ->{
                System.out.println("Hello from social science");
                switch (Sub_major_subject){
                    case "geography" -> System.out.print("Hello from geography");
                    case "civics" -> System.out.print("Hello from civics");
                    case "history" -> System.out.print("Hello from history");
                    case "economics" -> System.out.print("Hello from economics");
                }
            }
            default -> System.out.println("Mujhe nhi pata");
        }

    }
}
