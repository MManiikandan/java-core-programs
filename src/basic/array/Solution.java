package basic.array;

import java.util.Arrays;

public class Solution {

    public static int[] countPosNegZero(int[] arr){
        int posCount=0;
        int negCount=0;
        int zeroCount=0;
         for(int ele:arr){
             if(ele==0){
                 zeroCount++;
             }
             else if(ele>0){
                 posCount++;
             }
             else if(ele<0){
                 negCount++;
             }
         }

        return new int[]{posCount,negCount,zeroCount};
    }

    public static void main(String[] args) {
         int[] outArray=countPosNegZero(new int[]{-1,-2,-3});
         System.out.println(Arrays.toString(outArray));
    }
}
