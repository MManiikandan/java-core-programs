package basic.array;

import java.util.Arrays;

public class ReverseArray {

    public static void reverseArray(int[] arr){
         if(arr.length==1 || arr.length==0){
            return;
         }
         int startIndex=0;
         int endIndex=arr.length-1;
         while(startIndex<endIndex){
             int temp=arr[startIndex];
             arr[startIndex]=arr[endIndex];
             arr[endIndex]=temp;
             startIndex++;
             endIndex--;
         }
    }

    public static void main(String[] args) {
        int[] arr={};
        System.out.println(Arrays.toString(arr));
        reverseArray(arr);
        System.out.println(Arrays.toString(arr));
    }
}
