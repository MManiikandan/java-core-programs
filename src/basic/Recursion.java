package basic;

public class Recursion {

    public static int sumofDigitRecursive(int n){
        if(n==0){
            return 0;
        }
        return n%10 + sumofDigitRecursive(n/10);
    }
    public static int sumOfDigitsI(int num){
        int total=0;
        while(num>0){
            int digit=num%10;
            num/=10;
            total=total+digit;
        }
        return total;
    }
    public static void main(String[] args) {
//        System.out.println(Recursion.sumOfDigitsI(567));
        System.out.println(Recursion.sumofDigitRecursive(567));

    }
}
