// print 1-100
//public class Loop_Q_Practise {
//        public static void main(String[] args) {
//            for(int i = 1; i<=100; i++){
//                System.out.println(i);
//            }
//        }
//}

// print 100-1
//public class Loop_Q_Practise {
//    public static void main(String[] args) {
//        for(int i = 100; i>=1; i--){
//            System.out.println(i);
//        }
//    }
//}

// print all even numbers from 1-100
//public class Loop_Q_Practise {
//    public static void main(String[] args) {
//        for(int i = 1; i<=100; i++){
//            if(i%2==0){
//                System.out.println(i);
//            }
//        }
//    }
//}

// print all odd numbers from 1-100
//public class Loop_Q_Practise {
//    public static void main(String[] args) {
//        for(int i = 1; i<=100; i++){
//            if(i%2!=0){
//                System.out.println(i);
//            }
//        }
//    }
//}

// sum of first n natural numbers
//import java.util.Scanner;
//public class Loop_Q_Practise {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter a natural number:");
//        int n = sc.nextInt();
//        int sum = 0;
//        for(int i = 1; i<=n; i++){
//            sum += i;
//        }
//        System.out.println("Sum of first " + n + " natural numbers: " + sum);
//    }
//}

// factorial of a +ve number
//import java.util.Scanner;
//public class Loop_Q_Practise {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter a natural number:");
//        int n = sc.nextInt();
//        int fact = 1;
//        for(int i = 1; i<=n; i++){
//            fact *= i;
//        }
//        System.out.println("Factorial of " + n + " is: " + fact);
//    }
//}

// print table of a number
//import java.util.Scanner;
//public class Loop_Q_Practise {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter a natural number:");
//        int n = sc.nextInt();
//        for(int i = 1; i<=10; i++){
//            System.out.println(n + " x " + i + " = " + n*i);
//        }
//    }
//}

// count number of digits in a number
//import java.util.Scanner;
//public class Loop_Q_Practise {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter a natural number:");
//        int n = sc.nextInt();
//        int count = 0;
//        while(n!=0){
//            n = n/10;
//            count++;
//        }
//        System.out.println(count);
//    }
//}

// sum of digits in a number
//import java.util.Scanner;
//public class Loop_Q_Practise {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter a natural number:");
//        int n = sc.nextInt();
//        int num = n;
//        int sum = 0;
//        while(n!=0){
//            sum += n%10;
//            n = n/10;
//        }
//        System.out.println("Sum of digits of " + num + " is: "+sum);
//    }
//}

// reverse a number
//import java.util.Scanner;
//public class Loop_Q_Practise {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter a number:");
//        int n = sc.nextInt();
//        int num = 0;
//        while(n!=0){
//            int rem =  n%10;
//            num = num*10 + rem;
//            n = n/10;
//        }
//        System.out.println(num);
//    }
//}

// check palindrome
//import java.util.Scanner;
//public class Loop_Q_Practise {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter a number:");
//        int n = sc.nextInt();
//        int number = n;
//        int num = 0;
//        while(n!=0){
//            int rem =  n%10;
//            num = num*10 + rem;
//            n = n/10;
//        }
//        if(num==number) System.out.println("Palindrome");
//        else System.out.println("Not Palindrome");
//        System.out.println(num);
//    }
//}

// check if the number is prime number
//import java.util.Scanner;
//public class Loop_Q_Practise {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter a number:");
//        int n = sc.nextInt();
//        int count = 0;
//        for(int i = 2; i<n; i++){
//            if(n%i==0) count++;
//        }
//        if (n==0 || n==1) System.out.println("Neither prime nor composite");
//        if(count==0) System.out.println("Prime number");
//        else System.out.println("Not prime number");
//
//    }
//}

// print all prime numbers between 1-n
//import java.util.Scanner;
//public class Loop_Q_Practise {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter a number:");
//        int n = sc.nextInt();
//        for(int i = 2; i<=n; i++){
//            int count = 0;
//            for(int j = 2; j<i; j++){
//                if(i%j==0){
//                    count++;
//                }
//            }
//            if(count==0){
//                System.out.println(i + "is a prime number");
//            }
//        }
//    }
//}