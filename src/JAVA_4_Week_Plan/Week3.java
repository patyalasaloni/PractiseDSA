//package JAVA_4_Week_Plan;
//
//public class Week3 {
//    public static void bubbleSort(int arr[]){
//        int n = arr.length;
//        for(int i = 0; i<n-1; i++){
//            boolean swapped = false;
//            for(int j = 0; j<n-1-i; j++){
//                if(arr[j]>arr[j+1]){
//                    int temp = arr[j];
//                    arr[j] = arr[j+1];
//                    arr[j+1] = temp;
//                    swapped = true;
//                }
//            }
//            if(!swapped) break;
//        }
//    }
//
//    public static void main(String[] args) {
//        int arr[] = {2,4,3,1,0,9,3};
//        bubbleSort(arr);
//        for(int i : arr){
//            System.out.print(i + " ");
//        }
//    }
//}


//package JAVA_4_Week_Plan;
//
//public class Week3{
//    public static void selectionSort(int arr[]){
//        int n = arr.length;
//        for(int i = 0; i<n-1; i++){
//            int minIndex = i;
//            for(int j = i+1; j<n; j++){
//                if(arr[j]<arr[minIndex]){
//                    minIndex = j;
//                }
//            }
//            int temp = arr[i];
//            arr[i] = arr[minIndex];
//            arr[minIndex] = temp;
//        }
//    }
//
//    public static void main(String[] args) {
//        int arr[] = {2,1,5,4,7,4};
//        selectionSort(arr);
//        for(int i : arr){
//            System.out.print(i+" ");
//        }
//    }
//}

package JAVA_4_Week_Plan;
//
//public class Week3{
//    public static void selectionDesc(int arr[]){
//        int n = arr.length;
//        for(int i = 0; i<n-1; i++){
//            int maxIndex = i;
//            for(int j = i+1; j<n; j++){
//                if(arr[j]>arr[maxIndex]){
//                    maxIndex = j;
//                }
//            }
//            int temp = arr[i];
//            arr[i] = arr[maxIndex];
//            arr[maxIndex] = temp;
//        }
//
//    }
//
//    public static void main(String[] args) {
//        int arr[] = {1,2,3,4,5,2};
//        selectionDesc(arr);
//        for(int i : arr){
//            System.out.print(i+" ");
//        }
//    }
//}

//public class Week3{
//    public static int countSwaps(int arr[]){
//        int n = arr.length;
//        int swaps = 0;
//        for(int i = 0; i<n-1; i++){
//            boolean swapped = false;
//            for(int j = 0; j<n-1-i; j++){
//                if(arr[j]>arr[j+1]){
//                    int temp = arr[j];
//                    arr[j] = arr[j+1];
//                    arr[j+1] = temp;
//                    swapped = true;
//                    swaps++;
//                }
//            }
//            if(!swapped) break;
//        }
//        return swaps;
//    }
//    public static void main(String[] args) {
//        int arr[] = {2,4,3,1,0,9,3};
//        System.out.println(countSwaps(arr));
//    }
//}

//public class Week3{
//    public static int countComparision(int arr[]){
//        int n = arr.length;
//        int comparision = 0;
//        for(int i = 0; i<n-1; i++){
//            boolean swapped = false;
//            for(int j = 0; j<n-1-i; j++){
//                comparision++;
//                if(arr[j]>arr[j+1]){
//                    int temp = arr[j];
//                    arr[j] = arr[j+1];
//                    arr[j+1] = temp;
//                    swapped = true;
//                }
//            }
//            if(!swapped) break;
//        }
//        return comparision;
//    }
//    public static void main(String[] args) {
//        int arr[] = {2,4,3,1,0,9,3};
//        System.out.println(countComparision(arr));
//    }
//}


//public class Week3{
//    public static void sortEven(int arr[]){
//        int n = arr.length;
//        for(int i = 0; i<n-1; i++){
//            if(arr[i]%2 != 0) continue;
//            int minIndex = i;
//            for(int j = i+1; j<n; j++){
//                if(arr[j]%2==0){
//                    if(arr[j]<arr[minIndex]){
//                        minIndex = j;
//                    }
//                }
//            }
//            int temp = arr[i];
//            arr[i] = arr[minIndex];
//            arr[minIndex] = temp;
//        }
//    }
//
//    public static void main(String[] args) {
//        int arr[] = {2,1,5,4,7,4};
//        sortEven(arr);
//        for(int i : arr){
//            System.out.print(i+" ");
//        }
//    }
//}



public class Week3{
    public void profession(){
        System.out.println("Hello Patyala");
    }
}




