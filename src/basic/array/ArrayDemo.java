package basic.array;

import java.util.Arrays;

public class ArrayDemo {

    public static void printArrayFor(int[] arr){
        for(int index=0;index<=arr.length-1;index++){
            System.out.println(arr[index]);
        }
    }

    public static void printArrayEn(int[] arr){
        for(int ele:arr){
            System.out.println(ele);
        }
    }

    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        ArrayDemo.printArrayEn(arr);
    }
}
