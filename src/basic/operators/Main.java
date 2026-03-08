package basic.operators;

import java.util.Scanner;

public class Main {
    public static int[] getInput(){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter First number: ");
        int num1=input.nextInt();
        System.out.print("Enter Sec number: ");
        int num2=input.nextInt();
        return new int[]{num1, num2};
    }
    public static void main(String[] args) {
//        int[] inputs=Main.getInput();
//        System.out.println(Arithematic.add(inputs[0],inputs[1]));
//        System.out.println(Arithematic.sub(inputs[0],inputs[1]));
//        System.out.println(Arithematic.mul(inputs[0],inputs[1]));
//        System.out.println(Arithematic.div(inputs[0],inputs[1]));
//        System.out.println(Arithematic.mod(inputs[0],inputs[1]));
        Relational.relation();

    }
}
