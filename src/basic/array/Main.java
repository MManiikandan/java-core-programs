package basic.array;

public class Main {
    public static void main(String[] args) {
          int[] arr={2,3,4,5};
          CallByReferce.modifyArray(arr);
          System.out.println("modifyArrayMain");
          CallByReferce.printArray(arr);
    }
}
