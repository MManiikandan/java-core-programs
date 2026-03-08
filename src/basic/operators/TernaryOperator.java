package basic.operators;

public class TernaryOperator {

    public static void main(String[] args) {
       System.out.println(TernaryOperator.ternaryVote(-20));
    }
    public static String  ternaryVote(int age){
        return (age<1)?"Invalid Age"
                :((age>=18)?
                ((age<=20)?"Eligible ,Fresher":"Eligible, Not Fresher")
                :"Not Eligible For Vote");

    }
}
