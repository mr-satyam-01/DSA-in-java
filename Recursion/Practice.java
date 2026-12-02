public class Practice {
    
    
//==============================================================================================================
//recursion practice
//print name n times
//--------------------------------------------------------------------------
// public static void main(String[] args) {
//     printName("satyam", 5);
// }
// static void printName(String name, int n){
//     if(n==0){
// return;
//     }
//     System.out.println(name);
//     printName(name, n-1);
// }



//==============================================================================================================
//print count 1 to n times
// //--------------------------------------------------------------------------
// public static void main(String[] args) {
//     counting(0,10);
// }
// static void counting(int i, int n){
//     if(i==n){
//         return;
//     }
//     System.out.println(i);
//     counting(i+1,n);
// }
// }


//==============================================================================================================
//print sum of n numbers
//--------------------------------------------------------------------------
// public static void main(String[] args) {
//    System.out.println(sum(5));
// }

// static int sum(int n){
//     if(n==0){
//         return 0;
//     }else{
//         return n + sum(n-1);
//     }
// }
// }


// cd "/Users/satyamkumar/Documents/DSA in JAVA/DSA in JAVA"
//==============================================================================================================
//print factorial of n numbers
//--------------------------------------------------------------------------
public static void main(String[] args) {
    System.out.println(fact(5));
}

static int fact(int n){
    if(n==0){
        return 1;
    }else{
        return n * fact(n-1);
    }
}
}