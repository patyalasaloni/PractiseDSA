// Day1
//package JAVA_4_Week_Plan;

//public class Intro1java {
//    public static void main(String[] args) {
//        System.out.println("Hello World");
//        System.out.println("Saloni Patyala");
//        System.out.println("""
//                rfkrferferfreffff
//                hhgffddtyhhggffrt
//                """);
//        System.out.println("""
//                *
//                **
//                ***""");
//        System.out.println("Name: Saloni Patyala");
//        System.out.println("Course: B.Tech");
//        System.out.println("College: SVIET");
//    }
//}

// Day2

//package JAVA_4_Week_Plan;
//public class Intro1java {
//    public static void main(String[] args) {
//        int a = 2;
//        char ch = 'r';
//        byte b = 5;
//        short s = 53;
//        long l = 55356666L;
//        double d = 5.043344d;
//        float f = 5.0f;
//        boolean bool = true;
//        System.out.println(a);
//        System.out.println("value of character is: " +ch);
//        System.out.println(l);
//        System.out.println(a+b);
//        int val_ = b;
//        System.out.println(val_);
//        int val_2 = (int)l;
//        System.out.println(val_2);
//
//        String name = "Saloni Patyala";
//        int age = 30;
//        int []marks = {33,44,55,99};
//        System.out.println(marks[0]);
//
//    }
//}

//package JAVA_4_Week_Plan;
//public class Intro1java {
//    public static void main(String[] args) {
//        String name = "Saloni Patyala";
//        int age = 30;
//        float percentage = 90.0f;
//        char Grade = 'A';
//        System.out.println("Name : " + name);
//        System.out.println("Age : " + age);
//        System.out.println("Percentage : " + percentage);
//        System.out.println("Grade : " + Grade);
//    }
//}

// Day 4

//package JAVA_4_Week_Plan;
//import java.util.Scanner;
//public class Intro1java {
//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        System.out.println("Enter a number: ");
//        int n =  sc.nextInt();
//        if(n%2==0){
//            System.out.println("The number is even");
//        }
//        else{
//            System.out.println("The number is odd");
//        }
//    }
//}

// Check leap year
//package JAVA_4_Week_Plan;
//import java.util.Scanner;
//public class Intro1java {
//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        System.out.println("Enter a year: ");
//        int year =  sc.nextInt();
//        if(year%4==0){
//            System.out.println("This is a leap year");
//        }
//        else{
//            System.out.println("This is not a leap year");
//        }
//    }
//}

// Check absolute value
//package JAVA_4_Week_Plan;
//import java.util.Scanner;
//public class Intro1java {
//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        System.out.println("Enter any integer: ");
//        int n =  sc.nextInt();
//        if(n>=0){
//            System.out.println("The absolute value is: "+n);
//        }
//        else{
//            System.out.println("The absolute value is:"+(-1*n));
//        }
//    }
//}

// Profit loss
//package JAVA_4_Week_Plan;
//import java.util.Scanner;
//public class Intro1java {
//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        System.out.println("Enter cp: ");
//        int cp =  sc.nextInt();
//        System.out.println("Enter sp: ");
//        int sp =  sc.nextInt();
//        if(sp>cp){
//            System.out.println("You made a profit of "+(sp-cp));
//        }
//        else{
//            System.out.println("You made a loss of "+(cp-sp));
//        }
//    }
//}

// else-if ladder
//package JAVA_4_Week_Plan;
//import java.util.Scanner;
//public class Intro1java {
//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        System.out.println("Percentage: ");
//        int percentage =  sc.nextInt();
//        if(percentage>=90){
//            System.out.println("Grade: A+");
//        }
//        else if(percentage>=80){
//            System.out.println("Grade: A");
//        }
//        else if(percentage>=70){
//            System.out.println("Grade: B+");
//        }
//        else if(percentage>=60){
//            System.out.println("Grade: B");
//        }
//        else{
//            System.out.println("Fail");
//        }
//    }
//}

// Check a number is 3-digit or not.
//package JAVA_4_Week_Plan;
//import java.util.Scanner;
//public class Intro1java {
//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        System.out.println("Enter a number: ");
//        int n =  sc.nextInt();
//        if(n>99 && n<1000){
//            System.out.println("The number is 3-digit number");
//        }
//        else{
//            System.out.println("The number is not 3-digit number");
//        }
//    }
//}

// Greatest number from 3 inputs
//package JAVA_4_Week_Plan;
//import java.util.Scanner;
//public class Intro1java {
//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        System.out.println("Enter a number: ");
//        int n1 =  sc.nextInt();
//        System.out.println("Enter a number: ");
//        int n2 =  sc.nextInt();
//        System.out.println("Enter a number: ");
//        int n3 =  sc.nextInt();
//        if(n1>n2 && n1 > n3){
//            System.out.println("n1 is the greatest number");
//        }
//        else if(n2>n3){
//            System.out.println("n2 is the greatest number");
//        }
//        else{
//            System.out.println("n3 is the greatest number");
//        }
//    }
//}

// Nested if
// Divisible by 3 or 5 but not 15
//package JAVA_4_Week_Plan;
//import java.util.Scanner;
//public class Intro1java {
//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        System.out.println("Enter a number: ");
//        int n =  sc.nextInt();
//        if(n%3==0 || n%5==0){
//            if(n%15!=0){
//                System.out.println(n+ " divisible by 3 or 5 but not 15");
//            }
//            else{
//                System.out.println(n+ " divisible by 5 or 3 and 15 too");
//            }
//        }
//        else{
//            System.out.println("Not divisible by 5 or 3");
//        }
//    }
//}

// switch condition
//package JAVA_4_Week_Plan;
//import java.util.Scanner;
//public class Intro1java {
//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        System.out.println("Enter a day: ");
//        int day =  sc.nextInt();
//        switch (day){
//            case 1:
//                System.out.println("Monday");
//                break;
//            case 2:
//                System.out.println("Tuesday");
//                break;
//            case 3:
//                System.out.println("Wednesday");
//                break;
//            case 4:
//                System.out.println("Thursday");
//                break;
//            case 5:
//                System.out.println("Friday");
//                break;
//            case 6:
//                System.out.println("Saturday");
//                break;
//            case 7:
//                System.out.println("Sunday");
//                break;
//            default:
//                System.out.println("Invalid day");
//        }
//    }
//}

// Day 5

// Loops

//package JAVA_4_Week_Plan;
//public class Intro1java {
//    public static void main(String[] args) {
//        int n = 1;
//        while(n<=10){
//            System.out.println(n);
//            n++;
//        }
//    }
//}

//public class Intro1java {
//    public static void main(String[] args) {
//        int n = 10;
//        while(n>=0){
//            System.out.println(n);
//            n--;
//        }
//    }
//}

//public class Intro1java {
//    public static void main(String[] args) {
//        int n = 5;
//        int sum = 0;
//        while(n>=1){
//            sum += n;
//            n--;
//        }
//        System.out.println(sum);
//    }
//}

// Sum of digits
//public class Intro1java {
//    public static void main(String[] args) {
//        int sum = 0;
//        for(int n = 1; n<= 10; n++){
//            sum += n;
//        }
//        System.out.println(sum);
//    }
//}

//public class Intro1java {
//    public static void main(String[] args) {
//        for(int n = 20; n>=0; n-=2){
//            System.out.println(n);
//        }
//
//    }
//}

//public class Intro1java {
//    public static void main(String[] args) {
//        int n = 0;
//        do{
//            System.out.println(n);
//            n++;
//        }while(n<=10);
//    }
//}

//public class Intro1java {
//    public static void main(String[] args) {
//        for (int i = 1; i <= 10; i++) {
//            if (i % 2 == 0) continue;
//            System.out.println(i);
//        }
//    }
//}

//public class Intro1java {
//    public static void main(String[] args) {
//        for (int i = 1; i <= 10; i++) {
//            if (i==5){
//                break;
//            }
//            System.out.println(i);
//        }
//    }
//}

// Reverse a number
//public class Intro1java {
//    public static void main(String[] args) {
//        int n = 9287;
//        int rev = 0;
//        while(n!=0){
//            int digit = n%10;
//            rev = rev*10 + digit;
//            n = n/10;
//        }
//        System.out.println(rev);
//    }
//}

// Palindrome check
//import java.util.Scanner;
//public class Intro1java {
//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        System.out.println("Enter a number: ");
//        int n=sc.nextInt();
//        int real_n = n;
//        int rev = 0;
//        while(n!=0){
//            int digit = n%10;
//            rev = rev*10 + digit;
//            n = n/10;
//        }
//        if(real_n==rev){
//            System.out.println("The given number is a palindrome");
//        }
//        else {
//            System.out.println("The given number is not a palindrome");
//        }
//    }
//}

// Count digits
//public class Intro1java {
//    public static void main(String[] args) {
//        int n = 92876;
//        int num = n;
//        int count = 0;
//        while(n!=0){
//            n = n/10;
//            count++;
//        }
//        System.out.println("The number of digits in " +num+" is "+count);
//    }
//}

// Prime number
//import java.util.Scanner;
//public class Intro1java {
//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        System.out.println("Enter a number: ");
//        int n=sc.nextInt();
//        if(n<=1){
//            System.out.println("Not a prime number");
//            return;
//        }
//
//        int count = 0;
//        for (int i = 2; i < n; i++) {
//            if(n%i == 0){
//                count++;
//            }
//        }
//        if(count==0){
//            System.out.println("It's a prime number");
//        }
//        else{
//            System.out.println("It's not a prime number");
//        }
//    }
//}

// Fibonacci series
//import java.util.Scanner;
//public class Intro1java {
//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        System.out.println("Enter number of turns: ");
//        int num=sc.nextInt();
//        int a = 0, b = 1;
//        for (int i = 1; i <= num; i++) {
//            System.out.print(a+" ");
//            int next = a+b;
//            a = b;
//            b = next;
//        }
//    }
//}

// Strong number
//import java.util.Scanner;
//public class Intro1java {
//    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        System.out.println("Enter a number: ");
//        int n=sc.nextInt();
//        int real_n = n;
//        int sum = 0;
//        while(n!=0) {
//            int digit = n % 10;
//            int fact = 1;
//            for(int i=1;i<=digit;i++) {
//                fact = fact*i;
//            }
//            sum += fact;
//            n=n/10;
//        }
//        if (sum == real_n){
//            System.out.println(real_n+" is a strong number");
//        }
//        else{
//            System.out.println(real_n+" is not a strong number");
//        }
//    }
//}

// Day_6

// Pattern printing

//package JAVA_4_Week_Plan;
//public class Week1 {
//    public static void main(String[] args) {
//        int n = 4;
//        for (int i = 1; i <= n; i++) {
//            for (int j = 1; j <= i; j++) {
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//    }
//}

//public class Intro1java {
//    public static void main(String[] args) {
//        int n = 4;
//        for (int i = 1; i <= n; i++) {
//            for (int j = n; j >= i; j--) {
//                System.out.print("*");
//            }
//            System.out.println();
//        }
//    }
//}

//public class Intro1java {
//    public static void main(String[] args) {
//        int n = 4;
//        for (int i = 1; i <= n; i++) {
//            for (int j = 1; j <= i; j++) {
//                System.out.print(j);
//            }
//            System.out.println();
//        }
//    }
//}

//public class Intro1java {
//    public static void main(String[] args) {
//        int n = 4;
//        for (int i = 1; i <= n; i++) {
//            for (int j = 1; j <= i; j++) {
//                System.out.print(i);
//            }
//            System.out.println();
//        }
//    }
//}

//public class Intro1java {
//    public static void main(String[] args) {
//        int n = 4;
//        int num = 1;
//        for (int i = 1; i <= n; i++) {
//            for (int j = 1; j <= i; j++) {
//                System.out.print(num);
//                num++;
//            }
//            System.out.println();
//        }
//    }
//}

//public class Intro1java {
//    public static void main(String[] args) {
//        int n = 4;
//        int num = 1;
//        for (int i = 1; i <= n; i++) {
//            int val = 1;
//            for (int j = 1; j <= i; j++) {
//                System.out.print(val);
//                if(val==1) val = 0;
//                else val = 1;
//            }
//            System.out.println();
//        }
//    }
//}




