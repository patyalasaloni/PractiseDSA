//package JAVA_4_Week_Plan;

// Day8 and Day9

//public class Week2 {
//    static void printName(){
//        System.out.println("Saloni Patyala");
//    }
//
//    public static void main(String[] args) {
//        printName();
//        printName();
//    }
//}

//public class Week2{
//    static void spokenEngClassName(){
//        System.out.println("Our class name is EngWing");
//    }
//    static void trainerName(String name){
//        System.out.println("Trainer: "+name);
//    }
//
//    public static void main(String[] args) {
//        spokenEngClassName();
//        trainerName("Nisha Burnwal");
//        trainerName("Saloni Patyala");
//    }
//}

//public class Week2 {
//    static int add(int a, int b){
//        return a+b;
//    }
//
//    public static void main(String[] args) {
//        System.out.println("The sum is "+add(1,2));
//    }
//}

//public class Week2 {
//    static int add(int a,int b){
//        int total = a+b;
//        System.out.println("Total is "+total);
//        return total;
//    }
//    public static void main(String[] args) {
//        add(9,10);
//    }
//}

//public class Week2 {
//    static int sq_num(int n){
//        int square = n*n;
//        return square;
//    }
//    public static void main(String[] args) {
//        int n = 5;
//        System.out.println("Square of "+n+ " is "+sq_num(n));
//    }
//}

//public class Week2 {
//    static void greet(String name){
//        System.out.println("Welcome to our batch: "+name);
//    }
//    public static void main(String[] args) {
//        greet("Pratham Pandey");
//    }
//}

//public class Week2 {
//    static boolean even_odd(int n){
//        if(n%2==0){
//            return true;
//        }
//        else{
//            return false;
//        }
//    }
//
//    public static void main(String[] args) {
//        int num = 8;
//        int _num = 19;
//        System.out.println("Is "+num+ " even? "+even_odd(num));
//        System.out.println("Is "+_num+ " even? "+even_odd(_num));
//    }
//}

//public class Week2 {
//    static int greatestNum(int a, int b, int c){
//        if(a>b && a>c){
//            System.out.println(a +" is the greatest number");
//            return a;
//        }
//        else if(b>c){
//            System.out.println(b +" is the greatest number");
//            return b;
//        }
//        else{
//            System.out.println(c +" is the greatest number");
//            return c;
//        }
//    }
//
//    public static void main(String[] args) {
//        greatestNum(1,2,3);
//        greatestNum(22,6,3);
//    }
//}

//public class Week2 {
//    static int factorial(int n){
//        int fact = 1;
//        for(int i = 1; i<=n; i++){
//            fact = fact*i;
//        }
//        return fact;
//    }
//    public static void main(String[] args) {
//        int num = 10;
//        System.out.println("The factorial of " +num+ " is " +factorial(num));
//        System.out.println("The factorial of 5 is: " + factorial(5));
//    }
//}

//public class Week2 {
//    static int reverse(int n){
//        int rev = 0;
//        while(n!=0){
//            int digit = n%10;
//            rev = rev*10 + digit;
//            n = n/10;
//        }
//        return rev;
//    }
//
//    public static void main(String[] args) {
//        int num = 1234;
//        System.out.println("Reverse of "+num+ " is "+reverse(num));
//    }
//}

//public class Week2 {
//    static int countDigits(int n){
//        int count = 0;
//        while(n!=0){
//            n = n/10;
//            count++;
//        }
//        return count;
//    }
//    public static void main(String[] args) {
//        int num = 10117;
//        System.out.println("Number of digits in "+num+" is "+countDigits(num));
//    }
//}

//public class Week2 {
//    static int reverse(int n){
//        int number = n;
//        int rev = 0;
//        while(n!=0){
//            int digit = n%10;
//            rev = rev*10 + digit;
//            n = n/10;
//        }
//        if(number==rev){
//            System.out.println("Palindrome");
//        }
//        else{
//            System.out.println("Not Palindrome");
//        }
//        return rev;
//    }
//    public static void main(String[] args) {
//        int num = 121;
//        reverse(num);
//    }
//}

//public class Week2 {
//    static int sumDigits(int n){
//        int sum=0;
//        while(n!=0){
//            sum+=n%10;
//            n=n/10;
//        }
//        return sum;
//    }
//
//    public static void main(String[] args) {
//        int num = 1823;
//        System.out.println("Sum of digits of "+num+ " is "+sumDigits(num));
//    }
//}

//public class Week2 {
//    static int power_n(int a, int b){
//        int temp = 1;
//        for(int i=1; i<=b; i++){
//            temp = temp*a;
//        }
//        return temp;
//    }
//    public static void main(String[] args) {
//        System.out.println("Solution: "+power_n(5,3));
//        System.out.println("Solution: "+power_n(5,0));
//    }
//}

//public class Week2 {
//    static float power_n(int a, int b){
//        int temp = 1;
//        float result = 1f;
//        if(b<0){
//            b = -1*b;
//            for(int i=1; i<=b; i++){
//                temp = temp*a;
//            }
//            result = result/temp;
//        }
//        else{
//            for(int i=1; i<=b; i++){
//                temp = temp*a;
//            }
//            result = temp;
//        }
//        return result;
//    }
//    public static void main(String[] args) {
//        System.out.println("Solution: "+power_n(5,3));
//        System.out.println("Solution: "+power_n(2,-2));
//    }
//}

// Better way
//public class Week2 {
//
//    static float power_n(int a, int b) {
//
//        int temp = 1;
//
//        int exp = Math.abs(b);  // handles negative
//
//        for (int i = 1; i <= exp; i++) {
//            temp = temp * a;
//        }
//
//        if (b < 0) {
//            return 1.0f / temp;
//        }
//
//        return temp;
//    }
//
//    public static void main(String[] args) {
//        System.out.println("Solution: " + power_n(5, 3));
//        System.out.println("Solution: " + power_n(2, -2));
//    }
//}


// Day10

// Method Overloading

//package JAVA_4_Week_Plan;
//public class Week2 {
//    static int add(int a, int b) {
//        return a + b;
//    }
//    static int add(int a, int b, int c) {
//        return a + b + c;
//    }
//    static double add(double a, int b){
//        return a + b;
//    }
//    static double add(double a, double b){
//        return a + b;
//    }
//
//    public static void main(String[] args) {
//        System.out.println(add(7,8));
//        System.out.println(add(3,5,6));
//        System.out.println(add(23.5, 7));
//        System.out.println(add(23.5, 7.99));
//    }
//}

//public class Week2 {
//    static void print_(String name){
//        System.out.println(name);
//    }
//    static void print_(int age){
//        System.out.println(age);
//    }
//
//    public static void main(String[] args) {
//        print_("Nisha");
//        print_(26);
//    }
//}


//public class Week2 {
//    static double area(int radius){
//        double area = 3.14 * radius * radius;
//        return area;
//    }
//    static int area(int length, int breadth){
//        int area = length * breadth;
//        return area;
//    }
//
//    public static void main(String[] args) {
//        System.out.println("Area of circle is "+area(10));
//        System.out.println("Area of rectangle is "+area(10,4));
//    }
//}


//Day11

// 1-D Array

//package JAVA_4_Week_Plan;
//public class Week2 {
//    public static void main(String[] args) {
//        int []arr;
//        arr = new int[5];
//        arr[0] = 10;
//        arr[1] = 20;
//        arr[2] = 30;
//        arr[3] = 40;
//        arr[4] = 50;
//        for(int i = 0; i<5; i++){
//            System.out.println(arr[i]);
//        }
//    }
//}

//package JAVA_4_Week_Plan;
//public class Week2 {
//    public static void main(String[] args) {
//        int []arr;
//        arr = new int[5];
//        for(int i=0; i<5; i++){
//            arr[i]= i*10;
//        }
//        for(int i = 0; i<5; i++){
//            System.out.println(arr[i]);
//        }
//    }
//}

//package JAVA_4_Week_Plan;
//public class Week2 {
//    public static void main(String[] args) {
//        int []arr = {2,4,5,6,7};
//        for(int i = 0; i<arr.length; i++){
//            System.out.print(arr[i]+" ");
//        }
//    }
//}

//package JAVA_4_Week_Plan;
//public class Week2 {
//    public static void main(String[] args) {
//        int []arr = {2,4,5,6,7};
//        for(int value : arr){
//            System.out.println(value);
//        }
//    }
//}

//package JAVA_4_Week_Plan;
//public class Week2 {
//    public static void main(String[] args) {
//        int []arr = {2,4,5,6,7};
//        int sum = 0;
//        for(int i = 0; i<arr.length; i++){
//            sum += arr[i];
//        }
//        System.out.println("Sum of all elements of an array: "+sum);
//    }
//}

//package JAVA_4_Week_Plan;
//public class Week2 {
//    public static void main(String[] args) {
//        int []arr = {2,4,5,6,7,1};
//        int max = arr[0];
//        int index = 0;
//        for(int i = 1; i<arr.length; i++){
//            if(arr[i]>max){
//                max = arr[i];
//                index = i;
//            }
//        }
//        System.out.println("The maximum element is: "+max+ " at index: "+index);
//    }
//}

//package JAVA_4_Week_Plan;
//public class Week2 {
//    public static void main(String[] args) {
//        int []arr = {0,4,5,6,7,1};
//        int min = arr[0];
//        int index = 0;
//        for(int i = 1; i<arr.length; i++){
//            if(arr[i]<min){
//                min = arr[i];
//                index = i;
//            }
//        }
//        System.out.println("The minimum element is: "+min+ " at index: "+index);
//    }
//}

//package JAVA_4_Week_Plan;
//public class Week2 {
//    public static void main(String[] args) {
//        int []arr = {2,4,5,6,7,1};
//        for(int i = 0; i<arr.length/2; i++){
//            int temp = arr[i];
//            arr[i] = arr[arr.length-i-1];
//            arr[arr.length-i-1] = temp;
//        }
//        for(int i = 0; i<(arr.length); i++){
//            System.out.println(arr[i]);
//        }
//    }
//}

// Second maximum element
//package JAVA_4_Week_Plan;
//public class Week2 {
//    public static void main(String[] args) {
//        int []arr = {2,4,5,7,1};
//        int max = arr[0];
//        int smax = arr[0];
//        int index = 0;
//        for(int i = 1; i<arr.length; i++){
//            if(arr[i]>max){
//                max = arr[i];
//            }
//        }
//        for(int i = 1; i<arr.length; i++){
//            if(arr[i] != max && arr[i]>smax){
//                smax = arr[i];
//                index = i;
//            }
//        }
//        System.out.println("The second maximum element is: "+smax+ " at index: "+index);
//    }
//}

// Check array is sorted or not
//package JAVA_4_Week_Plan;
//public class Week2 {
//    public static void main(String[] args) {
//        int []arr = {2,3,4,5,6,6,8,9};
//        int count = 0;
//        for(int i=0;i<arr.length-1;i++){
//            if(arr[i]<=arr[i+1]){
//                count++;
//            }
//        }
//        if(count==arr.length-1){
//            System.out.println("SORTED ARRAY");
//        }
//        else{
//            System.out.println("NOT SORTED ARRAY");
//        }
//    }
//}

// Move zeros to end
//public class Week2 {
//    public static void main(String[] args) {
//        int []arr = {2,3,0,7,0,4};
//        int j = 0;
//        for(int i=0;i<arr.length;i++){
//            if(arr[i]!=0){
//                int temp = arr[i];
//                arr[i] = arr[j];
//                arr[j] = temp;
//                j++;
//            }
//        }
//        for(int i=0;i<arr.length;i++){
//            System.out.println(arr[i]);
//        }
//    }
//}

// Find duplicate
//public class Week2 {
//    public static void main(String[] args) {
//        int []arr = {2,3,0,7,0,2,4};
//        for(int i=0;i<arr.length;i++){
//            for(int j=i+1;j<arr.length;j++){
//                if(arr[i]==arr[j]){
//                    System.out.println("Duplicate: "+arr[i]);
//                }
//            }
//        }
//    }
//}

//public class Week2 {
//    public static void main(String[] args) {
//        int[] arr = {1, 2, 4, 5};
//        int n = 5;
//        int expectedSum = n * (n + 1) / 2;
//        int actualSum = 0;
//        for (int i = 0; i < arr.length; i++) {
//            actualSum += arr[i];
//        }
//        System.out.println("Missing: " + (expectedSum - actualSum));
//    }
//}

//public class Week2 {
//    public static void main(String[] args) {
//        int []arr = {7,7,6,5,4,4,1};
//        for(int i=0;i<arr.length;i++){
//            int count = 1;
//            for(int j=i+1;j<arr.length;j++){
//                if(arr[i]==arr[j]){
//                    count++;
//                }
//                System.out.println(arr[i]+" - "+count);
//            }
//        }
//    }
//}


// Day_12

// 2-D Arrays

//public class Week2 {
//    public static void main(String[] args) {
//        int arr[][] = {{2,3,4},{3,5,6},{9,8,7}};
//        for(int i=0;i<arr.length;i++){
//            for(int j=0;j<arr[i].length;j++){
//                System.out.print(arr[i][j]+" ");
//            }
//            System.out.println();
//        }
//    }
//}

//public class Week2 {
//    public static void main(String[] args) {
//        int arr[][];
//        arr = new int[2][3];
//        arr[0][0] = 1;
//        arr[0][1] = 2;
//        arr[0][2] = 3;
//        arr[1][0] = 4;
//        for(int i=0;i<arr.length;i++){
//            for(int j=0;j<arr[i].length;j++){
//                System.out.print(arr[i][j]+" ");
//            }
//            System.out.println();
//        }
//    }
//}

// Sum of all elements in 2D array
//public class Week2 {
//    public static void main(String[] args) {
//        int arr[][] = {{2,3,4},{3,5,6},{9,8,7}};
//        int sum = 0;
//        for(int i=0;i<arr.length;i++){
//            for(int j=0;j<arr[i].length;j++){
//                sum += arr[i][j];
//            }
//        }
//        System.out.println("Sum of all elements: "+sum);
//    }
//}

// Sum of each row elements in 2D array
//public class Week2 {
//    public static void main(String[] args) {
//        int arr[][] = {{2,3,4},{3,5,6},{9,8,7}};
//        int sum = 0;
//        for(int i=0;i<arr.length;i++){
//            sum = 0;
//            for(int j=0;j<arr[i].length;j++){
//                sum += arr[i][j];
//            }
//            System.out.println("Sum of all row"+(i+1)+" elements: "+sum);
//        }
//    }
//}

// Sum of each column elements in 2D array
//public class Week2 {
//    public static void main(String[] args) {
//        int arr[][] = {{2,3,4},{3,5,6},{9,8,7}};
//        int sum = 0;
//        for(int i=0;i<arr.length;i++){
//            sum = 0;
//            for(int j=0;j<arr[i].length;j++){
//                sum += arr[j][i];
//            }
//            System.out.println("Sum of all column"+(i+1)+" elements: "+sum);
//        }
//    }
//}

// Sum of diagonal elements in 2D array
//public class Week2 {
//    public static void main(String[] args) {
//        int arr[][] = {{2,3,4},{3,5,6},{9,8,8}};
//        int sum = 0;
//        for(int i=0;i<arr.length;i++){
//            for(int j=0;j<arr[i].length;j++){
//                if(i==j){
//                    sum += arr[i][j];
//                }
//            }
//        }
//        System.out.println("Sum of all diagonal elements: "+sum);
//    }
//}

// Transpose of a matrix
//public class Week2 {
//    public static void main(String[] args) {
//        int arr[][] = {{2,3,4},{3,5,6},{9,8,8}};
//        for(int i=0;i<arr.length;i++){
//            for(int j=i;j<arr[i].length;j++){
//                int temp = arr[i][j];
//                arr[i][j] = arr[j][i];
//                arr[j][i] = temp;
//            }
//        }
//        for(int i=0;i<arr.length;i++){
//            for(int j=0;j<arr[i].length;j++){
//                System.out.print(arr[i][j]+" ");
//            }
//            System.out.println();
//        }
//    }
//}

// Upper triangle matrix
//public class Week2 {
//    public static void main(String[] args) {
//        int arr[][] = {{2,3,4},{3,5,6},{9,8,8}};
//        for(int i=0;i<arr.length;i++){
//            for(int j=i;j<arr[i].length;j++){
//                System.out.print(arr[i][j]+" ");
//            }
//            System.out.println();
//        }
//    }
//}

//public class Week2 {
//    static int sum(int []arr){
//        int sum=0;
//        for(int i=0;i<arr.length;i++){
//            sum+=arr[i];
//        }
//        return sum;
//    }
//    public static void main(String[] args) {
//        int arr[] = {2,3,4,53,3};
//        int arr_[] = {2,7,8,9,0,6};
//        System.out.println(sum(arr));
//        System.out.println(sum(arr_));
//    }
//}

//public class Week2 {
//    static int findMax(int []arr){
//        int max = arr[0];
//        for(int i = 1; i<arr.length; i++){
//            if(arr[i]>max){
//                max = arr[i];
//            }
//        }
//        return max;
//    }
//
//    public static void main(String[] args) {
//        int []arr = {1,9,2,3,4,5};
//        System.out.println(findMax(arr));
//    }
//}

//public class Week2 {
//    static void reverse_arr(int arr[]){
//        for(int i = 0; i<(arr.length)/2; i++){
//            int temp = arr[i];
//            arr[i] = arr[arr.length-i-1];
//            arr[arr.length-i-1] = temp;
//        }
//    }
//
//    public static void main(String[] args) {
//        int arr[] = {2,3,4,0,7};
//        reverse_arr(arr);
//        for(int i : arr){
//            System.out.println(i);
//        }
//    }
//}

//public class Week2 {
//    static void sorted(int arr[]){
//        int count = 0;
//        for(int i=0;i<arr.length-1;i++){
//            if(arr[i]<=arr[i+1]){
//                count++;
//            }
//        }
//        if(count==arr.length-1){
//            System.out.println("Sorted array");
//        }
//        else{
//            System.out.println("Not sorted array");
//        }
//    }
//    public static void main(String[] args) {
//        int arr[] = {3,4,5,6,7};
//        sorted(arr);
//        int arr_[] = {3,4,5,6,0};
//        sorted(arr_);
//    }
//}


//public class Week2 {
//    static void moveZeros(int arr[]) {
//        int j = 0;
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] != 0) {
//                int temp = arr[i];
//                arr[i] = arr[j];
//                arr[j] = temp;
//                j++;
//            }
//        }
//    }
//
//    public static void main(String[] args) {
//        int arr[] = {7,0,8,0,9};
//        moveZeros(arr);
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i] + " ");
//        }
//    }
//}

//public class Week2 {
//    static int smax(int []arr){
//        int max = arr[0];
//        for (int i = 1; i < arr.length; i++) {
//            if(arr[i]>max){
//                max = arr[i];
//            }
//        }
//        int smax = arr[0];
//        for (int i = 1; i < arr.length; i++) {
//            if(arr[i]!=max && arr[i]>smax){
//                smax = arr[i];
//            }
//        }
//        return smax;
//    }
//
//    public static void main(String[] args) {
//        int arr[] = {2,3,6,7,5,9};
//        System.out.println(smax(arr));
//    }
//}


//public class Week2 {
//    static void palindrome(int arr[]){
//        int []arr_ = arr.clone();
//        for(int i = 0; i<(arr.length)/2; i++){
//            int temp = arr[i];
//            arr[i] = arr[arr.length-i-1];
//            arr[arr.length-i-1] = temp;
//        }
//        if(Arrays.equals(arr,arr_)){
//            System.out.println("Yes, it's a palindrome");
//        }
//        else{
//            System.out.println("No, it's not a palindrome");
//        }
//    }
//
//    public static void main(String[] args) {
//        int arr[] = {2,3,4,0,7};
//        int array[] = {1,2,3,2,1};
//        palindrome(arr);
//        palindrome(array);
//    }
//}

//Move Negatives to Left
//Row with Maximum Sum (2D Array)
//Matrix Boundary Print (Boss Level)
//concepts like == vs Arrays.equals()






