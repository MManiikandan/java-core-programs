package basic.array;

public class ReturnArrayMinAndMax {

    public static int findMin(int[] arr){
        int minValue=Integer.MAX_VALUE;
        for(int ele:arr){
            if(ele<minValue){
                minValue=ele;
            }
        }
        return minValue;
    }

    public static int findMax(int[] arr){
        int maxValue=Integer.MIN_VALUE;
        for(int ele:arr){
            if(ele>maxValue){
                maxValue=ele;
            }
        }
        return maxValue;
    }

    public static int[] minAndMax(int[] arr){
        if(arr.length<1){
            return new int[]{-1,-1};
        }
        if(arr.length==1){
            return new int[]{arr[0],arr[0]};
        }
          return new int[] {findMin(arr),findMax(arr)};
    }

    public static void main(String[] args) {
          int[] arr={20,-5,8,12};
          int[] arr1={};
          int[] arr2={-5};
          int[] minMax=minAndMax(arr2);
          System.out.println("MinValue "+minMax[0]);
          System.out.println("MaxValue "+minMax[1]);
    }
}
