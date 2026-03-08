package basic.array;

public class SecondLargestEle {
    public static int findSecondLargest(int[] arr){
        if(arr.length==1 || arr.length==0){
            return -1;
        }
        int largest=Integer.MIN_VALUE;
        int secondLargest=Integer.MIN_VALUE;
        for(int ele:arr){
            if(ele>largest){
                secondLargest=largest;
                largest=ele;
            }else if(ele>secondLargest && ele!=largest) {
                secondLargest=ele;
            }
        }
        if(secondLargest==Integer.MIN_VALUE){
            return largest;
        }
        return secondLargest;
    }

    public static void main(String[] args) {
             int[] arr={5,5,-5};
             System.out.println(findSecondLargest(arr));
    }
}
