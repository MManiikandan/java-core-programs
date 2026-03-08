package basic.array;

public class CallByReferce {
      public static void printArray(int[] arr) {
          for(int ele:arr){
              System.out.println(ele);
          }
      }
      public static void modifyArray(int[] arr){
          for(int i=0;i<=arr.length-1;i++){
              arr[i]=arr[i]*2;
          }
          System.out.println("modifyArray");
          CallByReferce.printArray(arr);
      }
}
