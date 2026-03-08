package basic.operators;

public class Increment {
    public static void main(String[] args) {
        int a=3;
        int b=4;
        int c=6;
        int d=a++ + ++a + --b - b++ + c--;
        System.out.println(d);
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
    }
}
