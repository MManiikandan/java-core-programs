package basic.conditionalstatements;

public class IfElseStatement {
    public static String eligibleForVote(int age){
        if(age<=1){
            return "Invalid Age";
        }
         if(age>=18){
            return "Eligible For Vote";
        }else{
            return "Not Eligible For Vote";
        }
    }
    public static void eligibleVote(int age){
        if(age<=1){
            System.out.println("Invalid Age");
        }
        else if(age>=18){
            System.out.println("Eligible For Vote");
            if(age<=20){
                System.out.println("Fresher For Vote");
            }else{
                System.out.println("Not Fresher For Vote");
            }
        }else{
            System.out.println("Not Eligible For Vote");
        }
    }
}
