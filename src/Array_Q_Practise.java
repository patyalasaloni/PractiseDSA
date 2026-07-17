// print array
//public class Array_Q_Practise {
//    public static void main(String[] args) {
//        int []arr = {2,4,5,6,7};
//        for(int i = 0; i<arr.length; i++){
//            System.out.print(arr[i]+" ");
//        }
//    }
//}

// change any array element
//public class Array_Q_Practise {
//    public static void main(String[] args) {
//        int []arr = {2,4,5,6,7};
//        arr[1] = 9;    //mutable
//        for(int i = 0; i<arr.length; i++){
//            System.out.print(arr[i]+" ");
//        }
//    }
//}

// print array in another way
// Also know as for each loop
// used to display only - cannot update/change anything
//public class Array_Q_Practise {
//    public static void main(String[] args) {
//        int []arr = {2,4,5,6,8,7};
//        for(int value : arr){
//            System.out.print(value+" ");
//        }
//    }
//}

// sum of all elements
//public class Array_Q_Practise {
//    public static void main(String[] args) {
//        int []arr = {2,4,5,6,7};
//        int sum = 0;
//        for(int i = 0; i<arr.length; i++){
//            sum += arr[i];
//        }
//        System.out.println("Sum of elements: "+sum);
//    }
//}

// minimum element in the array
//public class Array_Q_Practise {
//    public static void main(String[] args) {
//        int []arr = {2,4,5,6,7,1};
//        int min = arr[0];
//        int index = 0;
//        for(int i = 1; i<arr.length; i++){
//            if(arr[i]<min){
//                min = arr[i];
//                index = i;
//            }
//        }
//        System.out.println("The minimum element is: "+min+ " at index "+index);
//    }
//}

//maximum element in an array
//public class Array_Q_Practise {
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
//        System.out.println("The minimum element is: "+max+ " at index "+index);
//    }
//}

// passing an array to methods
//public class Array_Q_Practise {
//    public static void main(String[] args) {
//        int []arr = {2,4,5,6,7};
//        System.out.println(arr[2]);
//        change(arr);
//        System.out.println(arr[2]);  // not possible with variables
//    }
//    public static void change(int []brr){
//        brr[2] = 88;  //arr & brr are just pointing the address
//    }
//}

// We send variables with pass by value and arrays with pass by reference

// reverse an array
//public class Array_Q_Practise {
//    public static void main(String[] args) {
//        int []arr = {2,4,5,6,7,1,8};
//        int temp;
//        for(int i = 0; i<(arr.length)/2; i++){
//            temp = arr[i];
//            arr[i] = arr[(arr.length-1-i)];
//            arr[(arr.length-1-i)] = temp;
//        }
//        for(int i=0; i<arr.length; i++){
//            System.out.print(arr[i]+" ");
//        }
//    }
//}

// second maximum element in an array
//public class Array_Q_Practise {
//    public static void main(String[] args) {
//        int []arr = {2,4,5,6,7,1};
//        int max = arr[0];
//        int index = 0;
//        for(int i = 1; i<arr.length; i++){
//            if(arr[i]>max){
//                max = arr[i];
//            }
//        }
//        int smax = arr[0];
//        for(int j = 0; j<arr.length; j++){
//            if(arr[j]>smax && arr[j]!=max){
//                smax = arr[j];
//                index = j;
//            }
//        }
//        System.out.println("The second maximum element is: "+smax+ " at index "+index);
//    }
//}

// check if the array is sorted or not
//public class Array_Q_Practise {
//    public static void main(String[] args) {
//        int []arr = {1,2,3,4,5};
//        int count = 0;
//        for(int i = 0; i<arr.length-1; i++){
//            if(arr[i]>arr[i+1]){
//                count++;
//            }
//        }
//        if(count==0){
//            System.out.println("Sorted array");
//        }
//        else{
//            System.out.println("Unsorted array");
//        }
//    }
//}

//public class Array_Q_Practise {
//    public static void main(String[] args) {
//        int []arr = {1,0,2,0,3,0,4,5};
//        int temp;
//        int index = 0;
//        for(int i = 0; i<arr.length; i++){
//            if(arr[i]!=0){
//                temp = arr[i];
//                arr[i] = arr[index];
//                arr[index] = temp;
//                index++;
//            }
//        }
//        for(int i=0; i<arr.length; i++){
//            System.out.print(arr[i]+ " ");
//        }
//    }
//}


// Shallow vs. deep copy of arrays
//public class Array_Q_Practise {
//    public static void main(String[] args) {
//        int []arr = {2,4,5,6,7};
//        int []x = arr; // shallow copy
//        x[0] = 100;
//        System.out.println(arr[0]);
//    }
//}

//import java.util.Arrays;
//public class Array_Q_Practise {
//    public static void main(String[] args) {
//        int []arr = {2,4,5,6,7};
//        int []x = Arrays.copyOf(arr, arr.length); // deep copy
//        x[0] = 100;
//        System.out.println(arr[0]);
//        System.out.println(x[0]);
//    }
//}

// sort elements using with built-in method
//import java.util.Arrays;
//public class Array_Q_Practise {
//    public static void main(String[] args) {
//        int []arr = {2,4,5,6,7,0,6};
//        Arrays.sort(arr);
//        print(arr);
//    }
//    public static void print(int []arr){
//        for(int i=0; i<arr.length; i++){
//            System.out.print(arr[i]+" ");
//        }
//    }
//}

// Multiply odd indexed elements by 2 and add 10 to even one
//public class Array_Q_Practise {
//    public static void main(String[] args) {
//        int []arr = {2,4,5,6,7,0,6};
//        for(int i=0; i<arr.length; i++){
//            if(i%2==0){
//                arr[i] += 10;
//            }
//            else{
//                arr[i] *= 2;
//            }
//        }
//        for(int i=0; i<arr.length; i++){
//            System.out.print(arr[i]+" ");
//        }
//    }
//}

// Search in array
// Linear search
//public class Array_Q_Practise {
//    public static void main(String[] args) {
//        int []arr = {2,4,5,6,7,0,6};  //find 7
//        String found = "No";
//        int index = 0;
//        for(int i=0; i<arr.length; i++){
//            if(arr[i]==7){
//                found = "Yes";
//                index = i;
//                break;
//            }
//        }
//        if(found=="Yes"){
//            System.out.println("7 is found at index "+index);
//        }
//        else{
//            System.out.println("Not found");
//        }
//    }
//}

// Two Sum
//public class Array_Q_Practise {
//    public static void main(String[] args) {
//        int []arr = {1,4,4,6,7,2,6};
//        boolean found = false;
//        for(int i=0; i<arr.length-1; i++){
//            for(int j=i+1; j<arr.length; j++)
//                if(arr[i]+arr[j]==8){
//                    System.out.println("Sum of index "+i+" and "+j+ "= 8");
//                    found = true;
//            }
//            if(found == false){
//                System.out.println("No pairs found");
//            }
//        }
//    }
//}

// rotate array to left for n times.
// eg. rotate array {2,3,4,5,6} 2 times means starting ke 2 elements ko last mein karo like {4,5,6,2,3}
//public class Array_Q_Practise {
//    public static void main(String[] args) {
//        int []arr = {1,4,4,6,7,2,6};
//        boolean found = false;
//        for(int i=0; i<arr.length-1; i++){
//            for(int j=i+1; j<arr.length; j++)
//                if(arr[i]+arr[j]==8){
//                    System.out.println("Sum of index "+i+" and "+j+ "= 8");
//                    found = true;
//            }
//            if(found == false){
//                System.out.println("No pairs found");
//            }
//        }
//    }
//}

// missing an array element



